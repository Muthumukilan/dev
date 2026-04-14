package com.example.spring.security2.config;


import com.example.spring.security2.model.Roles;
import com.example.spring.security2.repo.UserDetailsRepo;
import org.springframework.beans.factory.annotation.Autowired;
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
public class UserDetailsConfig implements UserDetailsService{
    @Autowired
    private UserDetailsRepo userDetailsRepo;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        com.example.spring.security2.model.UserDetails uses=userDetailsRepo.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("no user found"));
        List<GrantedAuthority> authorities= uses.getRoles().stream().map(authori->new SimpleGrantedAuthority(authori.getAuthorizedRole())).collect(Collectors.toList());
        return new User(uses.getUsername(),uses.getPassword(),authorities);
    }
}
