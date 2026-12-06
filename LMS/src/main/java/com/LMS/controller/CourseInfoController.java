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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.LMS.entity.CourseInfo;
import com.LMS.service.CourseInfoService;
import com.LMS.util.RequestResponse;

@RestController
@RequestMapping("/courseinfo")
@CrossOrigin(origins = {"http://localhost:5173","http://localhost:5174"})
public class CourseInfoController {

	@Autowired
	private CourseInfoService service;

	@PostMapping("/{id}")
	public ResponseEntity<RequestResponse<CourseInfo>> addCourseInfo   (@RequestHeader("token") String token,
    @RequestPart("info") CourseInfo info,
    @PathVariable("id") int c_id,
    @RequestPart("video") List<MultipartFile> video) throws IOException {

		return service.addCourseInfo(token, info, c_id, video);
	}

	@GetMapping("/{id}")
	public ResponseEntity<RequestResponse<List<CourseInfo>>> getCourseInfo(@PathVariable int id,
			@RequestHeader("token") String token) {

		return service.getCourseInfo(id, token);
	}

	@PutMapping("/{id}")
	public ResponseEntity<RequestResponse<CourseInfo>> updateCourseInfo(@RequestHeader("token") String token,
			@PathVariable int id, @RequestPart CourseInfo info, @RequestPart int c_id,
			@RequestPart List<String> videoTitle, @RequestPart List<MultipartFile> video) throws IOException {

		return service.updateCourseInfo(token, id, info, c_id, videoTitle, video);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<RequestResponse<String>> deleteCourseInfo(@RequestHeader("token") String token,
			@PathVariable int id) {

		return service.deleteCourseInfo(token, id);
	}
}
