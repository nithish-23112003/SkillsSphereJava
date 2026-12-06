package com.LMS.dao;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.LMS.entity.Result;
import com.LMS.repository.AdminRepo;
import com.LMS.repository.ResultRepo;
import com.LMS.service.CloudinaryService;
import com.LMS.util.AuthenticationException;
import com.LMS.util.RequestResponse;
import com.LMS.util.ResourceNotFoundException;
import com.LMS.util.ResponseEasy;

@Repository
public class ResultDao {

    @Autowired
    private ResultRepo result;

    @Autowired
    private AdminRepo admin;
    @Autowired
    private CloudinaryService cloud;

    public ResponseEntity<RequestResponse<Result>> addResult(Result r, MultipartFile image, String token) throws IOException {
        ResponseEasy<Result> res = new ResponseEasy<>();
        if (admin.existsByToken(token)) {
            r.setImage(cloud.uploadImage(image));
            return new ResponseEntity<>(res.setResponse(HttpStatus.CREATED.value(), "Your Result is added", result.save(r)), HttpStatus.CREATED);
        }
        throw new AuthenticationException("Only admin can add the result");
    }

    public ResponseEntity<RequestResponse<List<Result>>> getResult() {
        ResponseEasy<List<Result>> res = new ResponseEasy<>();

        return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "All Result", result.findAll()), HttpStatus.OK);
    }

    public ResponseEntity<RequestResponse<Result>> removeResult(String token, int id) {
        ResponseEasy<Result> res = new ResponseEasy<>();

        if (admin.existsByToken(token)) {
            Optional<Result> r = result.findById(id);

            if (r.isEmpty()) {
                throw new ResourceNotFoundException("Result not found");
            }

            result.deleteById(id);

            return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "Your Result is DELETED", r.get()), HttpStatus.OK);
        }

        throw new AuthenticationException("Only admin can access the result");
    }
}