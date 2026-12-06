package com.LMS.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LMS.entity.Course;

public interface CourseRepo extends JpaRepository<Course, Integer> {
    Optional<Course> findByUserIdAndCourseId(UUID userId, int courseId);
}
