package com.sadhik.springSecurityJwt.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import com.sadhik.springSecurityJwt.Model.JwtUtility;
import com.sadhik.springSecurityJwt.Service.UsersDetailsServiceImpl;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

@Configuration
public class JwtFilter extends OncePerRequestFilter {


    private final UsersDetailsServiceImpl userDetailsService;

    private final JwtUtility jwtUtil;

    public JwtFilter(UsersDetailsServiceImpl userDetailsService, JwtUtility jwtUtil) {
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws java.io.IOException, ServletException {
        // Implement your JWT filter logic here
        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

           final String jwtToken = authHeader.substring(7);
            // jwtUtil.generateToken(jwtToken);
  // final String userName = jwtUtil.getUserName(jwtToken);
  final String userName;
try {
    userName = jwtUtil.getUserName(jwtToken);
} catch (Exception e) {
    filterChain.doFilter(request, response);   // continue as anonymous
    return;
}
  if (userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
UserDetails userDetails =
                    userDetailsService.loadUserByUsername(userName);

                    if (jwtUtil.isValid(jwtToken, userDetails.getUsername())) {

                // 8) Build the Authentication object that Spring Security expects
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,                        // credentials null — never store password
                                userDetails.getAuthorities() // roles/permissions
                        );
authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(authToken);

  }

           
            // Validate the JWT token and set authentication in the security context
        
            // You can use a JWT library to validate the token and extract user details
        
 }
  filterChain.doFilter(request, response);
    
    
    }}
