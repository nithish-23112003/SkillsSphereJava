package com.LMS.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.LMS.dao.ResultDao;
import com.LMS.entity.Result;
import com.LMS.util.RequestResponse;

@Service
public class ResultService {

    @Autowired
    private ResultDao result;

    public ResponseEntity<RequestResponse<Result>> addResult(Result r, MultipartFile image,String token) throws IOException {
        return result.addResult(r,image, token);
    }

    public ResponseEntity<RequestResponse<List<Result>>> getResult() {
        return result.getResult();
    }

    public ResponseEntity<RequestResponse<Result>> removeResult(String token, int id) {
        return result.removeResult(token, id);
    }
}