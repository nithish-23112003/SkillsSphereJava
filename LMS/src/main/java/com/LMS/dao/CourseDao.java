package com.LMS.dao;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.LMS.entity.Course;
import com.LMS.entity.User;
import com.LMS.repository.AdminRepo;
import com.LMS.repository.CourseRepo;
import com.LMS.repository.UserRepo;
import com.LMS.service.CloudinaryService;
import com.LMS.util.AuthenticationException;
import com.LMS.util.BadRequestException;
import com.LMS.util.RequestResponse;
import com.LMS.util.ResourceNotFoundException;
import com.LMS.util.ResponseEasy;

@Repository
public class CourseDao {

    @Autowired
    private AdminRepo admin;

    @Autowired
    private UserRepo user;

    @Autowired
    private CourseRepo course;

    @Autowired
    private CloudinaryService cloud;

    public ResponseEntity<RequestResponse<Course>> addCourse(Course c, String token, MultipartFile image) throws IOException {
        ResponseEasy<Course> res = new ResponseEasy<>();

        if (admin.existsByToken(token)) {
            String img = cloud.uploadImage(image);
            c.setImage(img);

            return new ResponseEntity<>(res.setResponse(HttpStatus.CREATED.value(), "Your course is added", course.save(c)), HttpStatus.CREATED);
        }

        throw new AuthenticationException("Only Admin can Access");
    }

    public ResponseEntity<RequestResponse<Course>> buyCourse(int id, String token) {

        ResponseEasy<Course> res = new ResponseEasy<>();

        if (!user.existsByToken(token)) {
            throw new AuthenticationException("User not found");
        }

        Optional<User> u = user.findByToken(token);

        if (u.isEmpty()) {
            throw new AuthenticationException("User not found");
        }

        Optional<Course> c = course.findById(id);

        if (c.isEmpty()) {
            throw new ResourceNotFoundException("Course not found");
        }

  
        for (Course existingCourse : u.get().getCourses()) {

            if (existingCourse.getCourseId() == c.get().getCourseId()) {
                throw new BadRequestException("Course already exists in your courses");
            }
        }

        
        u.get().getCourses().add(c.get());

        user.save(u.get());

        return new ResponseEntity<>(
            res.setResponse(
                HttpStatus.CREATED.value(),
                "Your course is added",
                c.get()
            ),
            HttpStatus.CREATED
        );
    }
    public ResponseEntity<RequestResponse<List<Course>>> getCourse() {
        ResponseEasy<List<Course>> res = new ResponseEasy<>();

        return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "All courses", course.findAll()), HttpStatus.OK);
    }

    public ResponseEntity<RequestResponse<List<Course>>> getCourseByUser(String token) {
        ResponseEasy<List<Course>> res = new ResponseEasy<>();

        if (!user.existsByToken(token)) {
            throw new AuthenticationException("User not found");
        }

        Optional<User> u = user.findByToken(token);

        if (u.isEmpty()) {
            throw new AuthenticationException("User not found");
        }

        return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "Your courses", u.get().getCourses()), HttpStatus.OK);
    }

    public ResponseEntity<RequestResponse<Course>> getCourseById(int id, String token) {
        ResponseEasy<Course> res = new ResponseEasy<>();

        if (!user.existsByToken(token)) {
            throw new AuthenticationException("User not found");
        }

        Optional<User> u = user.findByToken(token);

        if (u.isEmpty()) {
            throw new AuthenticationException("User not found");
        }

        if (!course.existsById(id)) {
            throw new ResourceNotFoundException("Course is not found");
        }

        Optional<Course> c = course.findByUserIdAndCourseId(u.get().getId(), id);

        if (c.isEmpty()) {
            throw new AuthenticationException("Course is not found in your list");
        }

        return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "Your course is here", c.get()), HttpStatus.OK);
    }

    public ResponseEntity<RequestResponse<Course>> deleteCourseById(int id, String token) {
        ResponseEasy<Course> res = new ResponseEasy<>();

        if (!admin.existsByToken(token)) {
            throw new AuthenticationException("Only Admin can access");
        }

        Optional<Course> c = course.findById(id);

        if (c.isEmpty()) {
            throw new ResourceNotFoundException("Course is not found");
        }

        course.deleteById(id);

        return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "Your course is deleted", c.get()), HttpStatus.OK);
    }

    public ResponseEntity<RequestResponse<Course>> getCourseByIdAdmin(int id, String token) {
        ResponseEasy<Course> res = new ResponseEasy<>();

        if (!admin.existsByToken(token)) {
            throw new AuthenticationException("Only Admin can access");
        }

        Optional<Course> c = course.findById(id);

        if (c.isEmpty()) {
            throw new ResourceNotFoundException("Course is not found");
        }

        return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "Your course is here", c.get()), HttpStatus.OK);
    }
}