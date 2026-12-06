package com.LMS.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.LMS.entity.CourseInfo;

public interface CourseInfoRepo extends JpaRepository<CourseInfo, Integer> {
	List<CourseInfo> findByCourseCourseId(int courseId);
}
