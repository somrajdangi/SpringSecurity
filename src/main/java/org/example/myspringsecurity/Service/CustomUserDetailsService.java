package org.example.myspringsecurity.Service;

import org.example.myspringsecurity.entity.Users;
import org.example.myspringsecurity.repository.UsersRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private UsersRepository usersRepository;

    public CustomUserDetailsService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        Users user=usersRepository.findByUserName(userName)
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"+userName));

        return User.builder()
                .username(user.getUserName())
                .password(user.getUserPassword())
                .roles(user.getRole())
                .build();
    }
}
