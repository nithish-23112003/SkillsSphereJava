package com.LMS.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.LMS.dao.UserDao;
import com.LMS.entity.User;
import com.LMS.util.RequestResponse;

@Service
public class UserService {

    @Autowired
    private UserDao user;

    public ResponseEntity<RequestResponse<User>> register(User u) {
        return user.register(u);
    }

    public ResponseEntity<RequestResponse<User>> findUser(UUID id,String token) {
        return user.findUser(id,token);
    }

    public ResponseEntity<RequestResponse<Object>> login(String email, String password) {
        return user.login(email, password);
    }

    public ResponseEntity<RequestResponse<List<User>>> findAllUser(String token) {
        return user.findAllUser(token);
    }
}