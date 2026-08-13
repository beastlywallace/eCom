package com.ecom.ecom.service;

import com.ecom.ecom.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ecom.ecom.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor

public class UserService {
    private final UserRepository userRepository;
    private Long nextId =1L;

    public List<User> fetchAllUser(){
        return userRepository.findAll();

    }

    public void addUser( User user ){

        userRepository.save(user);
    }

    public Optional<User> fetchAUser(Long id) {
        return userRepository.findById(id);
    }
    public boolean updateUser(Long id, User updatedUser){
        return userRepository.findById(id)
                .map(existingUser-> {
                    existingUser.setFirstName(updatedUser.getFirstName());
                    existingUser.setLastName(updatedUser.getLastName());
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);
    }
}
