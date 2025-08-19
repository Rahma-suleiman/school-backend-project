package com.example.school.service;


// import com.example.Restaurant.System.Repository.UserRepository;
// import com.example.Restaurant.System.Tables.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.school.entity.User;
import com.example.school.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> getAllUsers(){
        return userRepository.findAll(); }

    public Optional<User> getUsersById(Integer userId){
        return userRepository.findById(userId);}


    public User saveUser(User user) {
        return userRepository.save(user);
    }


    public User updateUser(Integer userId, User users){
        User existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Project not found with id" + userId));
        existingUser.setAddress(users.getAddress());
        existingUser.setMiddleName(users.getMiddleName());
        existingUser.setEmail(users.getEmail());
        existingUser.setUsername(users.getUsername());
        existingUser.setFirstName(users.getFirstName());
        existingUser.setLastName(users.getLastName());
        existingUser.setPhoneNumber(users.getPhoneNumber());

        return userRepository.save(existingUser);
    }

    public void deleteUsers(Integer userId){
        userRepository.deleteById(userId);}


    public boolean changePassword(Integer userId, String currentPassword, String newPassword) {
        User users = userRepository.findById(userId).orElse(null);
        if (users != null && passwordEncoder.matches(currentPassword, users.getPassword())) {
            users.setPassword(passwordEncoder.encode(newPassword)); // Update password
            userRepository.save(users);
            return true;
        }
        return false;
    }


}
