/*
package com.jumpstart.foodorderingsystem.service;

import com.jumpstart.foodorderingsystem.entity.User;
import com.jumpstart.foodorderingsystem.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

*/
/*
 * Spring Security does NOT know how to
 * read users from our database.
 *
 * This class teaches Spring Security
 * how to find a user by email.
 *//*

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {

        this.userRepository = userRepository;

    }

    */
/*
     * Spring calls this method whenever
     * it needs to authenticate someone.
     *//*

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)

                .orElseThrow(() ->

                        new UsernameNotFoundException(
                                "User not found"
                        ));

        return new org.springframework.security.core.userdetails.User(

                user.getEmail(),

                user.getPassword(),

                user.getRoles()

                        .stream()

                        .map(role ->

                                new SimpleGrantedAuthority(
                                        role.getName()
                                ))

                        .collect(Collectors.toList())

        );

    }

}*/
package com.jumpstart.foodorderingsystem.service;

import com.jumpstart.foodorderingsystem.entity.User;
import com.jumpstart.foodorderingsystem.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        return new org.springframework.security.core.userdetails.User(

                user.getEmail(),

                user.getPassword(),

                user.getRoles()
                        .stream()
                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
                        .collect(Collectors.toList())

        );
    }
}