package com.example.spring.security2.service;

import com.example.spring.security2.model.UserDetails;
import com.example.spring.security2.repo.UserDetailsRepo;
import com.example.spring.security2.request.UserRequest;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.stream.Collectors;

@Service
public class PasswordService {

    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    UserDetailsRepo userDetailsRepo;

    public ResponseEntity changePassword(String username,String password){
        if(userDetailsRepo.findByUsername(username).isPresent()){
            UserDetails user = userDetailsRepo.findByUsername(username).orElseThrow();
            String encodPassword = passwordEncoder.encode(password);
            user.setPassword(encodPassword);
            userDetailsRepo.save(user);
            return ResponseEntity.ok("Successfuly password changed");
        }
        return new ResponseEntity("User not found", HttpStatus.BAD_REQUEST);
    }

    public UsernamePasswordAuthenticationToken getAuthToken(UserRequest userRequest){
        if (userDetailsRepo.findByUsername(userRequest.getUsername()).isPresent() && (userRequest.getPassword().isBlank() || userRequest.getPassword().isEmpty())){
            UserDetails userDetails = userDetailsRepo.findByUsername(userRequest.getUsername()).orElseThrow();
            return new UsernamePasswordAuthenticationToken(userRequest.getUsername(),userDetails.getPassword());
        }
        return new UsernamePasswordAuthenticationToken(userRequest.getUsername(),userRequest.getPassword());
    }


    public String genJwt(Authentication authentication){
        if(null!=authentication){
            String secretKey="Yazhini-asd234aq45-weeeqdqsa2324sdcaf";
            Key key= Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
            String Jwt = Jwts.builder()
                    .setIssuer("Security Demo")
                    .setSubject("testing")
                    .claim("username",authentication.getName())
                    .claim("authorities",authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.joining(",")))
                    .signWith(key)
                    .compact();
            return Jwt;
        }
        return "";
    }
}
