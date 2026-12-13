package com.sadhik.springSecurityJwt.Service;

import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.sadhik.springSecurityJwt.DTO.AuthResponse;
import com.sadhik.springSecurityJwt.DTO.JWTUtilResponse;
import com.sadhik.springSecurityJwt.DTO.JwtDTO;
import com.sadhik.springSecurityJwt.DTO.LoginRequest;
import com.sadhik.springSecurityJwt.DTO.RegisterRequest;
import com.sadhik.springSecurityJwt.Model.JwtUtility;
import com.sadhik.springSecurityJwt.Model.Users;
import com.sadhik.springSecurityJwt.Repo.UserRepo;

@Service
public class MyuserDetailsService {
    
    private final UserRepo userRepo;


    private final BCryptPasswordEncoder encoder;

   private final AuthenticationManager authManager;

   private final JwtUtility jwtUtil;
   

    public MyuserDetailsService(UserRepo userRepo, AuthenticationManager authManager, BCryptPasswordEncoder encoder, JwtUtility jwtUtil) {
        this.userRepo = userRepo;
        this.authManager = authManager;
        // this.user = user;
        this.encoder = encoder;
        this.jwtUtil = jwtUtil;
    }
public Users registerUser(Users user) {
        return userRepo.save(user);
    }
public List<Users> getAllUsers() {
    return userRepo.findAll();
}

 public AuthResponse register(RegisterRequest request) {
        // 1) Business rule: username must be unique

        if (userRepo.findByUsername(request.getUsername()) != null) {
            return new AuthResponse("Username already exists", request.getUsername());
        }

        // 2) Business rule: hash the password before storing
       Users user = new Users();
        user.setUsername(request.getUsername());
       // user.setPassword(encoder.encode(request.getPassword()));
       user.setPassword(encoder.encode(request.getPassword()));
        userRepo.save(user);

        return new AuthResponse("Registered successfully", user.getUsername());
    }
        
    // public AuthResponse login(LoginRequest request) {
    //     try {
    //         Authentication auth = authManager.authenticate(
    //             new UsernamePasswordAuthenticationToken(
    //                 request.username(), request.password()));

    //         return new AuthResponse("Login successful", auth.getName());
    //     } catch (BadCredentialsException e) {
    //         throw e;
    //     }
    // }

    public JWTUtilResponse login(LoginRequest req) {
        Authentication auth = authManager.authenticate(
            new UsernamePasswordAuthenticationToken(req.username(), req.password()));

        String token = jwtUtil.generateToken(auth.getName());
        // long expiresInSeconds = jwtUtil.getAccessTokenExpirationSeconds();

        // return JWTUtilResponse.of(token, expiresInSeconds, auth.getName(), null);
        return new JWTUtilResponse(token, "Login successful");
    }
    
     public JwtDTO logedin(LoginRequest req) {
        Authentication auth = authManager.authenticate(
            new UsernamePasswordAuthenticationToken(req.username(), req.password()));

        String token = jwtUtil.generateToken(auth.getName());
         long expiresInSeconds = jwtUtil.getAccessTokenExpirationSeconds();

        return JwtDTO.of(token, expiresInSeconds, auth.getName(), null);
        
    }
}
