package com.sudeep.journal.controller;

import com.sudeep.journal.Entity.JournalEntry;
import com.sudeep.journal.Entity.User;
import com.sudeep.journal.repository.UserRepository;
import com.sudeep.journal.service.JournalEntryService;
import com.sudeep.journal.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.security.Security;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    // Not required now since role-based access is enabled and we don't want our normal users also to access all user's info. Instead we can make a separate Admin and we can provide him access
//    @GetMapping
//    public List<User> getAllUsers() {
//        return userService.getAll();
//    }


    // We have added the URL "/user" in SpringSecurity so that these 2 methods stay safe and secured and require only logged in users to use it
    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User userInDb = userService.findByUserName(userName);
        userInDb.setUserName(user.getUserName());
        userInDb.setPassword(user.getPassword());
        userService.saveUser(userInDb);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUserById(@RequestBody User user) {
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUserName(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}