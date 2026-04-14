package com.example.spring.security2.filter;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.stream.Collectors;

public class JWTGen extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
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
            response.setHeader("Jwt_Token",Jwt);
        }
        filterChain.doFilter(request,response);
    }
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return !request.getServletPath().equals("/TokenGen");
    }
}
