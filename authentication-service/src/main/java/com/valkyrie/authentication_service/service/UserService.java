package com.valkyrie.authentication_service.service;

import com.valkyrie.authentication_service.config.TokenConfig;
import com.valkyrie.authentication_service.model.User;
import com.valkyrie.authentication_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private static final BCryptPasswordEncoder ENCODER = new BCryptPasswordEncoder(12);

    private UserRepository repo;
    @Autowired
    private void setRepo(UserRepository repo) {this.repo = repo;}

    private AuthenticationManager authenticationManager;
    @Autowired
    private void setAuthenticationManager(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    private TokenConfig config;
    @Autowired
    private void setConfig(TokenConfig config) {this.config = config;}

    public ResponseEntity<String> signIn(User user) {

        if (repo.findById(user.getUsername()).orElse(null) != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("user already present...");
        }

        repo.save(
                user.setRole("ROLE_" + user.getRole().toUpperCase())
                        .setPassword(ENCODER.encode(user.getPassword()))
        );

        return ResponseEntity.status(HttpStatus.ACCEPTED).body("user saved successfully... please log in");
    }

    public ResponseEntity<String> logIn(User user) {
        String token = null;
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
        );

        if (authentication.isAuthenticated()) {
            token = config.generateToken(user.getUsername(), authentication.getAuthorities());
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(token);
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(token);
    }

    public ResponseEntity<User> getUser(String username) {
        HttpStatus status = HttpStatus.OK;
        User user = repo.findById(username).orElse(null);

        if (user == null) {
            status = HttpStatus.BAD_REQUEST;
        }

        return ResponseEntity.status(status).body(user);
    }
}
