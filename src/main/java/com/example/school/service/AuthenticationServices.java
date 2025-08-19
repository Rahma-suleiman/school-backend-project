package com.example.school.service;


import com.example.school.dto.LoginUserDTO;
import com.example.school.dto.RoleDTO;
import com.example.school.dto.UserRequest;
import com.example.school.entity.Role;
import com.example.school.entity.User;
import com.example.school.repository.RoleRepository;
// import com.example.Restaurant.System.DTO.LoginUserDTO;
// import com.example.Restaurant.System.DTO.RoleDTO;
// import com.example.Restaurant.System.DTO.UserRequest;
// import com.example.Restaurant.System.Repository.RoleRepository;
// import com.example.Restaurant.System.Tables.Role;
// import com.example.Restaurant.System.Tables.User;
// import com.example.Restaurant.System.Repository.UserRepository;
import com.example.school.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AuthenticationServices {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    @Autowired
    private EmailService emailService;

    @Autowired
    private RoleRepository roleRepository;

    public AuthenticationServices(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public Role saveRole(RoleDTO dto){
        Role role = new Role();
        role.setRoleName(dto.getRoleName());
        role.setStatus(1);
        return roleRepository.save(role);
    }

    public List<RoleDTO> getAllRoles() {
        List<Role> roles = roleRepository.findAll();
        return roles.stream().map(role -> {
            RoleDTO dto = new RoleDTO();
            dto.setRoleId(role.getRoleId());
            dto.setRoleName(role.getRoleName());
            dto.setStatus(role.getStatus());
            return dto;
        }).collect(Collectors.toList());
    }

    public User signup(UserRequest input) {
        Optional<Role> roles = roleRepository.findById(input.getRoleId());
        User users = new User();
        users.setUsername(input.getEmail());
        users.setEmail(input.getEmail());
        users.setFirstName(input.getFirstName());
        users.setLastName(input.getLastName());
        users.setPhoneNumber(input.getPhoneNumber());
        users.setMiddleName(input.getMiddleName());
        users.setAddress(input.getAddress());
        users.setPassword(passwordEncoder.encode(input.getPassword()));

        if (roles.isPresent()) {
            users.setRole(roles.get());
        } else {
            users.setRole(new Role());
        }

        // Generate activation token
        String token = UUID.randomUUID().toString();
        users.setActivationToken(token);

        // Save the user
        User savedUser = userRepository.save(users);

        // Send activation email
        String activationLink = "http://localhost:4200/HmySupport/auth/activate?token=" + token;
        emailService.sendActivationEmail(users.getEmail(), activationLink);

        return savedUser;
    }

    public User authenticate(LoginUserDTO input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getUsername(),
                        input.getPassword()
                )
        );

        return userRepository.findByUsername(input.getUsername())
                .orElseThrow();
    }

    public Role updateRole(Long roleId, RoleDTO dto) {
        Role role = roleRepository.findById(roleId).orElseThrow(() -> new RuntimeException("Role not found"));
        role.setRoleName(dto.getRoleName());
        role.setStatus(dto.getStatus());
        return roleRepository.save(role);
    }

    public void deleteRole(Long roleId) {
        roleRepository.deleteById(roleId);
    }

    public Role hideRole(Long roleId) {
        Role role = roleRepository.findById(roleId).orElseThrow(() -> new RuntimeException("Role not found"));
        role.setStatus(0); // Assuming 0 means hidden
        return roleRepository.save(role);
    }

    public Role getRoleById(Long roleId) {
        return roleRepository.findById(roleId).orElseThrow(() -> new RuntimeException("Role not found"));
    }
}

