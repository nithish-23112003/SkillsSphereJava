package com.LMS.dao;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;

import com.LMS.entity.Admin;
import com.LMS.entity.User;
import com.LMS.repository.AdminRepo;
import com.LMS.repository.UserRepo;
import com.LMS.service.JwtService;
import com.LMS.util.AuthenticationException;
import com.LMS.util.BadRequestException;
import com.LMS.util.RequestResponse;
import com.LMS.util.ResourceNotFoundException;
import com.LMS.util.ResponseEasy;

@Repository
public class UserDao {

    @Autowired
    private UserRepo user;

    @Autowired
    private JwtService jwt;

    @Autowired
    private AdminRepo admin;

    public ResponseEntity<RequestResponse<User>> register(User u) {
        ResponseEasy<User> res = new ResponseEasy<>();

        if (u.getEmail() == null || u.getMobile() == 0 || u.getName() == null || u.getPassword() == null) {
            throw new BadRequestException("All the field is required");
        }

        if (user.existsByEmail(u.getEmail()) || user.existsByMobile(u.getMobile())  || admin.existsByEmail(u.getEmail()) || admin.existsByMobile(u.getMobile())) {
            throw new BadRequestException("Email or mobile is already exists");
        }

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String token = jwt.generateToken(u.getEmail());

        u.setToken(token);
        u.setPassword(encoder.encode(u.getPassword()));

        return new ResponseEntity<>(res.setResponse(HttpStatus.CREATED.value(), "User successfully registered", user.save(u)), HttpStatus.CREATED);
    }

    public ResponseEntity<RequestResponse<User>> findUser(UUID id,String token) {
    	ResponseEasy<User> res = new ResponseEasy<>();

    	Optional<User> u = user.findById(id);

    	if (u.isEmpty()) {
    	    throw new ResourceNotFoundException("User NOT FOUND");
    	}

    	if ( admin.existsByToken(token)||u.get().getId().equals(id)) {
    	    return new ResponseEntity<>(
    	        res.setResponse(HttpStatus.OK.value(), "User found", u.get()),
    	        HttpStatus.OK
    	    );
    	}

    	throw new AuthenticationException("u cannot access it");
        
        
    }

    public ResponseEntity<RequestResponse<Object>> login(String email, String Password) {
        ResponseEasy<Object> res = new ResponseEasy<>();

        Optional<User> u = user.findByEmail(email);
        Optional<Admin> a = admin.findByEmail(email);

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        if (u.isPresent()) {
            if (!encoder.matches(Password, u.get().getPassword())) {
                throw new AuthenticationException("Password is incorrect");
            }

            String token = jwt.generateToken(u.get().getEmail());
            u.get().setToken(token);
            user.save(u.get());

            return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "User successfully Login", u.get()), HttpStatus.OK);
        }

        if (a.isPresent()) {
            if (!encoder.matches(Password, a.get().getPassword())) {
                throw new AuthenticationException("Password is incorrect");
            }

            String token = jwt.generateToken(a.get().getEmail());

            Admin a1 = a.get();

            System.out.println("OLD TOKEN: " + a1.getToken());

            a1.setToken(token);

            System.out.println("NEW TOKEN: " + a1.getToken());

            admin.save(a1);

            System.out.println("SAVED TOKEN: " + a1.getToken());

            return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "Admin successfully Login", a1), HttpStatus.OK);
        }

        throw new ResourceNotFoundException("User or Admin NOT FOUND");
    }

    public ResponseEntity<RequestResponse<List<User>>> findAllUser(String token) {
        ResponseEasy<List<User>> res = new ResponseEasy<>();

        if (!admin.existsByToken(token)) {
            throw new AuthenticationException("Only Admin can Access");
        }

        return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "All User", user.findAll()), HttpStatus.OK);
    }
}