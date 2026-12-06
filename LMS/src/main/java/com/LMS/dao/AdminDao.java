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
import com.LMS.repository.AdminRepo;
import com.LMS.repository.UserRepo;
import com.LMS.service.JwtService;
import com.LMS.util.AuthenticationException;
import com.LMS.util.BadRequestException;
import com.LMS.util.RequestResponse;
import com.LMS.util.ResourceNotFoundException;
import com.LMS.util.ResponseEasy;

import jakarta.transaction.Transactional;

@Repository
public class AdminDao {

    @Autowired
    private AdminRepo admin;

    @Autowired
    private JwtService jwt;
    @Autowired 
    private UserRepo user;

    public ResponseEntity<RequestResponse<Admin>> add(String token, Admin a) {
        ResponseEasy<Admin> res = new ResponseEasy<>();

        if (!admin.existsByToken(token)) {
            throw new AuthenticationException("Only admin can do the work");
        }

        if (admin.existsByEmail(a.getEmail()) || admin.existsByMobile(a.getMobile()) || user.existsByEmail(a.getEmail()) || user.existsByMobile(a.getMobile()) ) {
            throw new BadRequestException("Already mobile or email exists");
        }

        if (a.getPassword() == null) {
            throw new BadRequestException("Please enter the password");
        }

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String token1 = jwt.generateToken(a.getEmail());

        a.setToken(token1);
        a.setPassword(encoder.encode(a.getPassword()));

        return new ResponseEntity<>(res.setResponse(HttpStatus.CREATED.value(), "Admin successfully registered", admin.save(a)), HttpStatus.CREATED);
    }

    public ResponseEntity<RequestResponse<Admin>> findAdmin(UUID id,String token) {
        ResponseEasy<Admin> res = new ResponseEasy<>();
        
        Optional<Admin> a = admin.findById(id);
        if(!admin.existsByToken(token)) {
        	throw new AuthenticationException("only admin can access");
        }

        if (a.isEmpty()) {
            throw new ResourceNotFoundException("Admin NOT FOUND");
        }

        return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "Admin found", a.get()), HttpStatus.OK);
    }

    public ResponseEntity<RequestResponse<List<Admin>>> findAllUser(String token) {
        ResponseEasy<List<Admin>> res = new ResponseEasy<>();

        if (!admin.existsByToken(token)) {
            throw new AuthenticationException("Only Admin can Access");
        }

        return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "All Admin", admin.findAll()), HttpStatus.OK);
    }
    @Transactional
    public ResponseEntity<RequestResponse<Admin>> updateAdmin(Admin a, String token) {
        ResponseEasy<Admin> res = new ResponseEasy<>();

        if (!admin.existsByToken(token)) {
            throw new AuthenticationException("Only Admin can Access");
        }

        Optional<Admin> resAdmin = admin.findById(a.getId());

        if (resAdmin.isEmpty()) {
            throw new ResourceNotFoundException("Admin NOT FOUND");
        }

        Admin oldAdmin = resAdmin.get();

        a.setPassword(oldAdmin.getPassword());
        a.setToken(oldAdmin.getToken());
        a.setName(oldAdmin.getName());

        if (a.getEmail() == null) {
            a.setEmail(oldAdmin.getEmail());
        }

        if (a.getMobile() == 0) {
            a.setMobile(oldAdmin.getMobile());
        }

        admin.deleteById(oldAdmin.getId());

        return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "Admin updated", admin.save(a)), HttpStatus.OK);
    }

    @Transactional
    public ResponseEntity<RequestResponse<Admin>> removeAdmin(String token, String email) {
        ResponseEasy<Admin> res = new ResponseEasy<>();

        if (!admin.existsByToken(token)) {
            throw new AuthenticationException("Only Admin can Access");
        }

        Optional<Admin> resAdmin = admin.findByEmail(email);

        if (resAdmin.isEmpty()) {
            throw new ResourceNotFoundException("Admin NOT FOUND");
        }

        Admin resAd = resAdmin.get();

        admin.deleteById(resAd.getId());

        return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "Admin deleted", resAd), HttpStatus.OK);
    }
}