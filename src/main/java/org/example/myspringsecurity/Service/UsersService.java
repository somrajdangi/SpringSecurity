package org.example.myspringsecurity.Service;

import org.example.myspringsecurity.entity.Users;
import org.example.myspringsecurity.repository.UsersRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsersService {

    private final UsersRepository usersRepository;

    public UsersService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public Optional<Users> findByUserName(String userName){
        return usersRepository.findByUserName(userName);
    }

}
