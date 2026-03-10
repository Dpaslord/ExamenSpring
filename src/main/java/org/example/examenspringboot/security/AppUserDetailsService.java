package org.example.examenspringboot.security;

import org.example.examenspringboot.model.UsersDB;
import org.example.examenspringboot.repository.UserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AppUserDetailsService implements UserDetailsService {

    private UserRepository userRepository;

    public AppUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UsersDB> userDB = userRepository.findUsersDBByEmail(username);
        if (userDB.isEmpty()) {
            throw  new UsernameNotFoundException("Username not found : "+username);
        }
        UserDetails user = User.withUsername(username)
                .password("{noop}"+userDB.get().getPassword())
                .roles("ADMIN")
                .build();

        return user;
    }
}
