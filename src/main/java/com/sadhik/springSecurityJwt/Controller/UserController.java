package com.sadhik.springSecurityJwt.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.sadhik.springSecurityJwt.DTO.AuthResponse;
import com.sadhik.springSecurityJwt.DTO.JWTUtilResponse;
import com.sadhik.springSecurityJwt.DTO.JwtDTO;
import com.sadhik.springSecurityJwt.DTO.LoginRequest;
import com.sadhik.springSecurityJwt.DTO.RegisterRequest;
import com.sadhik.springSecurityJwt.Model.Users;
import com.sadhik.springSecurityJwt.Service.MyuserDetailsService;

import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
public class UserController {

    private final MyuserDetailsService userService;

    public UserController(MyuserDetailsService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String user(HttpServletRequest request) throws Exception {
        return request.getSession().getId();
    }

    @PostMapping("/register")
    // public Users register(@RequestBody Users user) {
    //     return userService.registerUser(user);
    // }
    public AuthResponse register(@RequestBody RegisterRequest user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    // public AuthResponse login(@RequestBody LoginRequest user) {
    //     return userService.login(user);
    // }

     public JWTUtilResponse login(@RequestBody LoginRequest user) {
        return userService.login(user);
    }
    
    @GetMapping("/users")
    public List<Users> getMethodName() {
        return userService.getAllUsers();
    }

    @PostMapping("/logedin")
    public JwtDTO logedin(@RequestBody LoginRequest user) {
        return userService.logedin(user);
    }
    
}
