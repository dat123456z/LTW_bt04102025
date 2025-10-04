package com.example.demo.services;

//UserService.java

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {
 private final UserRepository userRepository;

 public UserService(UserRepository userRepository) {
     this.userRepository = userRepository;
 }

 public List<User> allUsers() {
     List<User> users = new ArrayList<>();
     userRepository.findAll().forEach(users::add);
     return users;
 }
}
