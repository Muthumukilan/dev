package com.example.spring.security2.controller;

import com.example.spring.security2.config.AuthProvider;
import com.example.spring.security2.repo.UserDetailsRepo;
import com.example.spring.security2.request.UserRequest;
import com.example.spring.security2.service.PasswordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
public class Controller {

    private final AuthenticationManager authenticationManager;

    public Controller(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }
    @Autowired
    private AuthProvider AuthProvider;

    @Autowired
    private PasswordService passwordService;

    @PostMapping("/passwordChange")
    public ResponseEntity changePassword(@RequestBody UserRequest userRequest){
        return passwordService.changePassword(userRequest.getUsername(),userRequest.getPassword());
    }

    @PostMapping("/TokenGen")
    public ResponseEntity genToken(@RequestBody UserRequest userRequest){
        UsernamePasswordAuthenticationToken authenticationToken = passwordService.getAuthToken(userRequest);
        try {
            Authentication auth = authenticationManager.authenticate(authenticationToken);
            String jwt = passwordService.genJwt(auth);
            return ResponseEntity.ok().header("Jwt_Token",jwt).build();
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @GetMapping("/testing1")
    public String testing1(){
        return "testing1";
    }
    @PostMapping("/testing1")
    public String testingPost1(){
        return "testing1";
    }
    @GetMapping("/testing2")
    public String testing2(){
        return "testing2";
    }
    @GetMapping("/testing3")
    public String testing3(){
        return "testing3";
    }

}
