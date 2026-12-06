package com.LMS.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.LMS.dao.AdminDao;
import com.LMS.entity.Admin;
import com.LMS.util.RequestResponse;

@Service
public class AdminService {

    @Autowired
    private AdminDao admin;

    public ResponseEntity<RequestResponse<Admin>> add(String token, Admin a) {
        return admin.add(token, a);
    }

    public ResponseEntity<RequestResponse<Admin>> findAdmin(UUID id,String token) {
        return admin.findAdmin(id,token);
    }

    public ResponseEntity<RequestResponse<List<Admin>>> findAllUser(String token) {
        return admin.findAllUser(token);
    }

    public ResponseEntity<RequestResponse<Admin>> updateAdmin(Admin a, String token) {
        return admin.updateAdmin(a, token);
    }

    public ResponseEntity<RequestResponse<Admin>> removeAdmin(String token, String email) {
        return admin.removeAdmin(token, email);
    }
}