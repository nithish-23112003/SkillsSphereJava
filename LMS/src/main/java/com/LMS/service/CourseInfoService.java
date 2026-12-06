package com.LMS.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.LMS.dao.CourseInfoDao;
import com.LMS.entity.CourseInfo;
import com.LMS.util.RequestResponse;

@Service
public class CourseInfoService {

    @Autowired
    private CourseInfoDao courseInfo;

    public ResponseEntity<RequestResponse<CourseInfo>> addCourseInfo(String token, CourseInfo info, int c_id,  List<MultipartFile> video) throws IOException {
        return courseInfo.addCourseInfo(token, info, c_id, video);
    }

    public ResponseEntity<RequestResponse<List<CourseInfo>>> getCourseInfo(int id, String token) {
        return courseInfo.getCourseInfo(token, id);
    }

    public ResponseEntity<RequestResponse<CourseInfo>> updateCourseInfo(String token, int id,CourseInfo info, int c_id, List<String> videoTitle, List<MultipartFile> video) throws IOException {
        return courseInfo.updateCourseInfo(token, id, info, c_id, videoTitle, video);
    }

    public ResponseEntity<RequestResponse<String>> deleteCourseInfo(String token, int id) {
        return courseInfo.deleteCourseInfo(token, id);
    }
}