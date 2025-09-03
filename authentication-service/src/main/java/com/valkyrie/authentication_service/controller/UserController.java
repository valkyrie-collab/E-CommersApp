package com.valkyrie.authentication_service.controller;

import com.valkyrie.authentication_service.model.User;
import com.valkyrie.authentication_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    private UserService service;
    @Autowired
    private void setService(UserService service) {this.service = service;}

    @PostMapping("/sign-in")
    public ResponseEntity<String> signIn(@RequestBody User user) {return service.signIn(user);}

    @PostMapping("/log-in")
    public ResponseEntity<String> logIn(@RequestBody User user) {return service.logIn(user);}

    @GetMapping("/find-user")
    public ResponseEntity<User> findUser(@RequestParam String username) {return service.getUser(username);}
}
