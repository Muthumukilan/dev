package com.example.demo4.config;

import com.example.demo4.repo.UserDetailsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserDetailsProvider implements UserDetailsService {

    @Autowired
    private UserDetailsRepo userDetailsRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        com.example.demo4.model.UserDetails user = userDetailsRepo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("user not found"));
        List<GrantedAuthority> authorities = user.getRoles().stream().map(roles -> new SimpleGrantedAuthority(roles.getAuthorizedRole())).collect(Collectors.toList());
        return new User(user.getUsername(),user.getPassword(),authorities);
    }
}
