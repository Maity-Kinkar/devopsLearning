package com.devops.demo.services;

import com.devops.demo.entity.Users;
import com.devops.demo.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UsersRepository usersRepository;
    public void createUser(Users users) {
        usersRepository.save(users);
    }
}
