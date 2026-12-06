package com.LMS.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.LMS.entity.Result;
import com.LMS.service.ResultService;
import com.LMS.util.RequestResponse;

@RestController
@RequestMapping("/result")
@CrossOrigin(origins = {"http://localhost:5173","http://localhost:5174"})
public class ResultController {

    @Autowired
    private ResultService service;

    @PostMapping
    public ResponseEntity<RequestResponse<Result>> addResult(@RequestHeader("token") String token,@RequestPart("image") MultipartFile image, @RequestPart Result r) throws IOException {
        return service.addResult(r, image,token);
    }

    @GetMapping
    public ResponseEntity<RequestResponse<List<Result>>> getAllResult() {
        return service.getResult();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RequestResponse<Result>> removeResult(@RequestHeader("token") String token, @PathVariable int id) {
        return service.removeResult(token, id);
    }
}
