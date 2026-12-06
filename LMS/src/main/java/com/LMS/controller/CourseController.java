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

import com.LMS.entity.Course;
import com.LMS.service.CourseService;
import com.LMS.util.RequestResponse;

@RestController
@RequestMapping("/course")
@CrossOrigin(origins = {"http://localhost:5173","http://localhost:5174"})
public class CourseController {

    @Autowired
    private CourseService service;

    @PostMapping
    public ResponseEntity<RequestResponse<Course>> addCourse(@RequestHeader("token") String token, @RequestPart Course c, @RequestPart MultipartFile image) throws IOException {
        return service.addCourse(c, token, image);
    }

    @PostMapping("/buy/{id}")
    public ResponseEntity<RequestResponse<Course>> buyCourse(@PathVariable int id, @RequestHeader("token") String token) {
        return service.buyCourse(id, token);
    }

    @GetMapping
    public ResponseEntity<RequestResponse<List<Course>>> getCourse() {
        return service.getCourse();
    }

    @GetMapping("/user")
    public ResponseEntity<RequestResponse<List<Course>>> getCourseByUser(@RequestHeader("token") String token) {
        return service.getCourseByUser(token);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RequestResponse<Course>> getCourseById(@PathVariable int id, @RequestHeader("token") String token) {
        return service.getCourseById(id, token);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RequestResponse<Course>> deleteCourseById(@PathVariable int id, @RequestHeader("token") String token) {
        return service.deleteCourseById(id, token);
    }

    @GetMapping("/admin/{id}")
    public ResponseEntity<RequestResponse<Course>> getCourseByIdAdmin(@PathVariable int id, @RequestHeader("token") String token) {
        return service.getCourseByIdAdmin(id, token);
    }
}
