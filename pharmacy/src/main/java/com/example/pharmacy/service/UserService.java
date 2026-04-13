package com.example.pharmacy.service;

import com.example.pharmacy.entity.User;
import com.example.pharmacy.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder=passwordEncoder;
    }

    // REGISTER USER
    public String registerUser(User user) {

        user.setRole("ROLE_USER");
        user.setPassword(passwordEncoder.encode(user.getPassword()));//hashes the password
        userRepository.save(user);//save the user to db
        return "User Registered Successfully";//return response msg to controller
    }

    // LOGIN USER
    public User loginUser(User loginUser) {
        Optional<User> optionalUser = userRepository.findByEmail(loginUser.getEmail());
         //fetch user from db using email
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();

            if (passwordEncoder.matches(loginUser.getPassword(), user.getPassword())) {
                return user;
            }
        }

        throw new RuntimeException("Invalid Credentials");
    }

    // GET ALL USERS
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // GET USER BY ID
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // DELETE USER
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}