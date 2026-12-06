package com.LMS.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.LMS.entity.User;
import com.LMS.service.UserService;
import com.LMS.util.RequestResponse;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = {"http://localhost:5173","http://localhost:5174"})
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public ResponseEntity<RequestResponse<User>> register(@RequestBody User u) {
        return service.register(u);
    }

    @PostMapping("/login")
    public ResponseEntity<RequestResponse<Object>> login(@RequestBody User u) {
        return service.login(u.getEmail(),u.getPassword());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RequestResponse<User>> findUser(@PathVariable UUID id,@RequestHeader("token") String token) {
        return service.findUser(id,token);
    }

    @GetMapping("/all")
    public ResponseEntity<RequestResponse<List<User>>> findAllUser(@RequestHeader("token") String token) {
        return service.findAllUser(token);
    }
}

