package com.LMS.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.LMS.dao.CourseDao;
import com.LMS.entity.Course;
import com.LMS.util.RequestResponse;

@Service
public class CourseService {

    @Autowired
    private CourseDao course;

    public ResponseEntity<RequestResponse<Course>> addCourse(Course c, String token, MultipartFile image) throws IOException {
        return course.addCourse(c, token, image);
    }

    public ResponseEntity<RequestResponse<Course>> buyCourse(int id, String token) {
        return course.buyCourse(id, token);
    }

    public ResponseEntity<RequestResponse<List<Course>>> getCourse() {
        return course.getCourse();
    }

    public ResponseEntity<RequestResponse<List<Course>>> getCourseByUser(String token) {
        return course.getCourseByUser(token);
    }

    public ResponseEntity<RequestResponse<Course>> getCourseById(int id, String token) {
        return course.getCourseById(id, token);
    }

    public ResponseEntity<RequestResponse<Course>> deleteCourseById(int id, String token) {
        return course.deleteCourseById(id, token);
    }

    public ResponseEntity<RequestResponse<Course>> getCourseByIdAdmin(int id, String token) {
        return course.getCourseByIdAdmin(id, token);
    }
}