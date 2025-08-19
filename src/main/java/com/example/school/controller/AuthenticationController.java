package com.example.school.controller;


// import com.example.Restaurant.System.DTO.LoginResponse;
// import com.example.Restaurant.System.DTO.LoginUserDTO;
// import com.example.Restaurant.System.DTO.RoleDTO;
// import com.example.Restaurant.System.DTO.UserRequest;
// import com.example.Restaurant.System.Repository.UserRepository;
// import com.example.Restaurant.System.Services.AuthenticationServices;
// import com.example.Restaurant.System.Services.JwtService;
// import com.example.Restaurant.System.Tables.Role;
// import com.example.Restaurant.System.Tables.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.school.dto.LoginResponse;
import com.example.school.dto.LoginUserDTO;
import com.example.school.dto.RoleDTO;
import com.example.school.dto.UserRequest;
import com.example.school.entity.Role;
import com.example.school.entity.User;
import com.example.school.repository.UserRepository;
import com.example.school.service.AuthenticationServices;
import com.example.school.service.JwtService;

import java.util.List;
import java.util.Optional;

@RequestMapping("/api/auth")
@RestController
@CrossOrigin
public class AuthenticationController {
    private final JwtService jwtService;
    
    private final AuthenticationServices authenticationService;

    public AuthenticationController(JwtService jwtService, AuthenticationServices authenticationService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
    }

    public UserRepository userRepository;

    @PostMapping("/signup")
    public ResponseEntity<User> register(@RequestBody UserRequest userRequest) {
        User registeredUser = authenticationService.signup(userRequest);

        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticate(@RequestBody LoginUserDTO loginUserDto) {
        User authenticatedUser = authenticationService.authenticate(loginUserDto);

        String jwtToken = jwtService.generateToken(authenticatedUser);

        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(jwtToken);
        loginResponse.setExpiresIn(jwtService.getExpirationTime());
        loginResponse.setUserId(authenticatedUser.getUserId());
        loginResponse.setUsername(authenticatedUser.getUsername());
        loginResponse.setEmail(authenticatedUser.getEmail());
        loginResponse.setFirstName(authenticatedUser.getFirstName());
        loginResponse.setLastName(authenticatedUser.getLastName());
        loginResponse.setMiddleName(authenticatedUser.getMiddleName());
        loginResponse.setAddress(authenticatedUser.getAddress());
        loginResponse.setPhoneNumber(authenticatedUser.getPhoneNumber());
        loginResponse.setRoleName(authenticatedUser.getRole().getRoleName());
        return ResponseEntity.ok(loginResponse);
    }

    @GetMapping("/activate")
    public ResponseEntity<String> activateUser(@RequestParam String token) {
        Optional<User> optionalUser = userRepository.findByActivationToken(token);

        if (optionalUser.isPresent()) {
            User users = optionalUser.get();
            users.setActive(true); // Activate the user
            users.setActivationToken(null); // Clear the activation token
            userRepository.save(users); // Save the changes

            return ResponseEntity.ok("User successfully activated.");
        } else {
            return ResponseEntity.badRequest().body("Invalid activation token.");
        }
    }

    @PostMapping("/addRole")
    public ResponseEntity<Role> saveRole(@RequestBody RoleDTO roleDto) {
        Role savedRole = authenticationService.saveRole(roleDto);
        return ResponseEntity.ok(savedRole);
    }

    @GetMapping("/role")
    public ResponseEntity<List<RoleDTO>> getAllRoles() {
        List<RoleDTO> roles = authenticationService.getAllRoles();
        return ResponseEntity.ok(roles);
    }

    @PutMapping("/{roleId}")
    public ResponseEntity<Role> updateRole(@PathVariable Long roleId, @RequestBody RoleDTO roleDto) {
        Role updatedRole = authenticationService.updateRole(roleId, roleDto);
        return ResponseEntity.ok(updatedRole);
    }

    @DeleteMapping("/deleterole/{roleId}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long roleId) {
        authenticationService.deleteRole(roleId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{roleId}/hide")
    public ResponseEntity<Role> hideRole(@PathVariable Long roleId) {
        Role hiddenRole = authenticationService.hideRole(roleId);
        return ResponseEntity.ok(hiddenRole);
    }

    @GetMapping("/role/{roleId}")
    public ResponseEntity<Role> getRoleById(@PathVariable Long roleId) {
        Role role = authenticationService.getRoleById(roleId);
        return ResponseEntity.ok(role);
    }


}

