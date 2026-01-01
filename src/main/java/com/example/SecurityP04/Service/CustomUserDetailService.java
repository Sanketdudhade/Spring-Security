package com.example.SecurityP04.Service;

import com.example.SecurityP04.Entity.AppUser;
import com.example.SecurityP04.Entity.Role;
import com.example.SecurityP04.Repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser user=userRepository.findByUsername(username)
                .orElseThrow(()->new UsernameNotFoundException("User Not Found "+username));
        System.out.println("Found username = "+user.getUsername()+" / "+user.getPassword());

        return  new User(user.getUsername(),user.getPassword(),user.isEnabled(),true,true,true,user.getRoles().stream().map(role -> new SimpleGrantedAuthority(role.getName())).toList());
    }
}
