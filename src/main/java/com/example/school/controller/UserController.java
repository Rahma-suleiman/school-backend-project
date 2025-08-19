package com.example.school.controller;

import org.checkerframework.checker.units.qual.A;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.example.school.dto.PasswordChangeRequest;
import com.example.school.dto.UserRequest2;
import com.example.school.entity.User;
import com.example.school.service.UserService;

import lombok.With;

import static org.junit.jupiter.api.Assertions.fail;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private final UserService userService;

    // it helps to map User (entity) to UserRequest2 (DTO) and vice versa.
    private final ModelMapper modelMapper; 

// Best practice: Uses constructor injection instead of @Autowired on fields.

    public UserController(UserService userService, ModelMapper modelMapper) {
        this.userService = userService;
        this.modelMapper = modelMapper;
    }

    // What This Method(authenticatedUser) Does in Simple Terms
    // It retrieves the logged-in user from Spring Security.
    // It returns the user details in the HTTP response.
    // This method is useful when a user wants to view their own profile information.
    // EXAMPLE: 

        // If a user with the following details is logged in:
        // User {
        //     id: 1,
        //     username: "john_doe",
        //     email: "john@example.com"
        // }

        // A GET /api/users/me request would return:
        // {
        //     "id": 1,
        //     "username": "john_doe",
        //     "email": "john@example.com"
        //  }
         


    // ResponseEntity return an HTTP response containing a User object AND allows customization of the response status, headers, and body.  
    @GetMapping("/me") // or /api/users/me. ---Returns the currently logged-in user.
    public ResponseEntity<User> authenticatedUser() {
        // The Authentication object holds details about the logged-in user, such as username, roles, and credentials
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication(); //SecurityContextHolder.getContext().getAuthentication() retrieves the currently authenticated user's security context from Spring Security.
        // Since the principal is typically an instance of User (a custom UserDetails implementation), we cast it to User.
            // What Does Casting Mean?
                // Casting is the process of converting one data type into another
                // authentication.getPrincipal() returns an Object (or sometimes UserDetails).
                // Since we know that the principal is an instance of User, we cast it to User.
                // This tells Java: "Treat this object as a User."
            // Why is Casting Necessary Here?
            //     getPrincipal() returns a generic Object (or UserDetails).
            //     We need to access User-specific fields (e.g., username, email).
            //     Without casting, Java would not allow direct access to User methods.
            // Example to Illustrate Casting:
                //Without Casting (Compilation Error)
                    // Object obj = "Hello";
                    // System.out.println(obj.length());  // ❌ Error: Cannot find method 'length()'
                // With Casting (Works Correctly)
                    // Object obj = "Hello";
                    // String str = (String) obj;  // ✅ Casting to String
                    // System.out.println(str.length());  // ✅ Works fine
                // NOT THIS
                    // Example: Integer x = (Integer) "Hello"; ❌ (This will fail).

        User currentUser = (User) authentication.getPrincipal(); //authentication.getPrincipal() returns the principal (the currently authenticated user).
        return ResponseEntity.ok(currentUser);
        // Returns an HTTP 200 OK response with the User object as the body.
        // The response contains details of the currently authenticated user.
    }

    @GetMapping  // or (/api/users) endpoint
    public ResponseEntity<List<User>> getAllUsers(){
        List<User> usersList = userService.getAllUsers();
        return new ResponseEntity<>(usersList, HttpStatus.OK);
    }

    @GetMapping("/{userId}") // or (/api/users/{userId})
    public ResponseEntity<User> getUsersById(@PathVariable("userId") Integer userId){
        Optional<User> users = userService.getUsersById(userId);
        if (users.isPresent()){
            return new ResponseEntity<>(users.get(),HttpStatus.OK);
        }else {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);}
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserRequest2> updateUser(
            @PathVariable Integer userId,
            @RequestBody UserRequest2 userRequest2) {
        try {
            Optional<User> existingUserOptional = userService.getUsersById(userId);
            if (existingUserOptional.isPresent()) {
                User existingUser = existingUserOptional.get();

                // Update user properties
                existingUser.setFirstName(userRequest2.getFirstName());
                existingUser.setLastName(userRequest2.getLastName());
                existingUser.setAddress(userRequest2.getAddress());
                existingUser.setPhoneNumber(userRequest2.getPhoneNumber());
                existingUser.setEmail(userRequest2.getEmail());
                existingUser.setUsername(userRequest2.getUsername());

                // Save updated user
                userService.saveUser(existingUser);

                // Map updated entity to DTO for response
                UserRequest2 updatedUserResponse = new UserRequest2();
                updatedUserResponse.setFirstName(existingUser.getFirstName());
                updatedUserResponse.setLastName(existingUser.getLastName());
                updatedUserResponse.setAddress(existingUser.getAddress());
                updatedUserResponse.setPhoneNumber(existingUser.getPhoneNumber());
                updatedUserResponse.setEmail(existingUser.getEmail());
                updatedUserResponse.setUsername(existingUser.getUsername());

                return ResponseEntity.ok(updatedUserResponse);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            e.printStackTrace(); // Log the exception
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }




    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUsers(@PathVariable("userId") Integer userId){
        userService.deleteUsers(userId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/changepassword/{userId}")
    public ResponseEntity<String> changePassword(@PathVariable Integer userId,
                                                 @RequestBody PasswordChangeRequest passwordChangeRequest) {
        try {
            if (userService.changePassword(userId, passwordChangeRequest.getCurrentPassword(), passwordChangeRequest.getNewPassword())) {
                return ResponseEntity.ok("Password changed successfully.");
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Current password is incorrect.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error changing password.");
        }
    }
}




