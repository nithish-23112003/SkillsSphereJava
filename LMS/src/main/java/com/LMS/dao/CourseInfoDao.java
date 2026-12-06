
package com.LMS.dao;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.LMS.entity.Course;
import com.LMS.entity.CourseInfo;
import com.LMS.entity.User;
import com.LMS.repository.AdminRepo;
import com.LMS.repository.CourseInfoRepo;
import com.LMS.repository.CourseRepo;
import com.LMS.repository.UserRepo;
import com.LMS.service.CloudinaryService;
import com.LMS.util.AccessDeniedException;
import com.LMS.util.AuthenticationException;
import com.LMS.util.BadRequestException;
import com.LMS.util.RequestResponse;
import com.LMS.util.ResourceNotFoundException;
import com.LMS.util.ResponseEasy;

@Repository
public class CourseInfoDao {

    @Autowired
    private AdminRepo admin;

    @Autowired
    private UserRepo user;

    @Autowired
    private CourseRepo course;

    @Autowired
    private CourseInfoRepo courseInfo;

    @Autowired
    private CloudinaryService cloud;

    public ResponseEntity<RequestResponse<CourseInfo>> addCourseInfo(
            String token,
            CourseInfo info,
            int c_id,
            List<MultipartFile> video) throws IOException {

        ResponseEasy<CourseInfo> res = new ResponseEasy<>();

        if (!admin.existsByToken(token)) {
            throw new AuthenticationException("Only admin can add course information");
        }

        Optional<Course> result = course.findById(c_id);

        if (result.isEmpty()) {
            throw new ResourceNotFoundException("Course does not exist");
        }

        if (info.getVideoDetail().size() != video.size()) {
            throw new BadRequestException("Video title and video count must be same");
        }

        Map<String, String> videoDetail = new HashMap<>();

        for (Map.Entry<String, String> entry : info.getVideoDetail().entrySet()) {

            String title = entry.getKey();

            int index = new java.util.ArrayList<>(
                    info.getVideoDetail().keySet()
            ).indexOf(title);

            String link = cloud.uploadVideo(video.get(index));

            videoDetail.put(title, link);
        }

        info.setCourse(result.get());
        info.setVideoDetail(videoDetail);

        CourseInfo saved = courseInfo.save(info);

        return new ResponseEntity<>(
                res.setResponse(
                        HttpStatus.CREATED.value(),
                        "Course information added",
                        saved
                ),
                HttpStatus.CREATED
        );
    }
    public ResponseEntity<RequestResponse<CourseInfo>> updateCourseInfo( String token,int id, CourseInfo info,int c_id, List<String> videoTitle, List<MultipartFile> video) throws IOException {

        ResponseEasy<CourseInfo> res = new ResponseEasy<>();

        if (!admin.existsByToken(token)) {
            throw new AuthenticationException( "Only admin can update course information");
        }

        Optional<CourseInfo> result = courseInfo.findById(id);

        if (result.isEmpty()) {
            throw new ResourceNotFoundException("Course information does not exist");
        }

        CourseInfo existing = result.get();

        if (info.getTitle() != null) {
            existing.setTitle(info.getTitle());
        }

        if (c_id != 0) {

            Optional<Course> c = course.findById(c_id);

            if (c.isEmpty()) {
                throw new ResourceNotFoundException( "Course does not exist");
            }

            existing.setCourse(c.get());
        }

        if (video != null && !video.isEmpty()) {

            if (videoTitle == null || videoTitle.size() != video.size()) {

                throw new BadRequestException(  "Video title and video count must be same");
            }

            Map<String, String> videoDetail = new HashMap<>();

            for (int i = 0; i < video.size(); i++) {

                String link = cloud.uploadVideo(video.get(i));

                videoDetail.put( videoTitle.get(i),link);
            }

            existing.setVideoDetail(videoDetail);
        }

        CourseInfo updated = courseInfo.save(existing);

        return new ResponseEntity<>( res.setResponse(HttpStatus.OK.value(),"Course information updated",updated), HttpStatus.OK);
    }

    public ResponseEntity<RequestResponse<String>> deleteCourseInfo(String token,int id) {

        ResponseEasy<String> res = new ResponseEasy<>();

        if (!admin.existsByToken(token)) {
            throw new AuthenticationException("Only admin can delete course information");
        }

        if (!courseInfo.existsById(id)) {
            throw new ResourceNotFoundException("Course information does not exist");
        }

        courseInfo.deleteById(id);

        return new ResponseEntity<>(res.setResponse( HttpStatus.OK.value(),"Course information deleted", "Deleted successfully"),  HttpStatus.OK);
    }

    public ResponseEntity<RequestResponse<List<CourseInfo>>> getCourseInfo(String token, int id) {
        ResponseEasy<List<CourseInfo>> res = new ResponseEasy<>();
        List<CourseInfo> info = courseInfo.findByCourseCourseId(id);
        if (info.isEmpty()) {
            throw new ResourceNotFoundException("Course information does not exist");
        }
        System.out.println(admin.existsByToken(token));
        if (admin.existsByToken(token)) {
            return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "Course information", info), HttpStatus.OK);
        }
        Optional<User> u = user.findByToken(token);
        if (u.isEmpty()) {
            throw new AuthenticationException("Invalid user token");
        }
        boolean enrolled = false;
        for (Course c : u.get().getCourses()) {
            if (c.getCourseId() == id) {
                enrolled = true;
                break;
            }
        }
        if(admin.existsByToken(token)){
       	 return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "Course information", info), HttpStatus.OK);
       }
        
        
        if (!enrolled) {
            throw new AccessDeniedException("You are not enrolled in this course");
        }
        return new ResponseEntity<>(res.setResponse(HttpStatus.OK.value(), "Course information", info), HttpStatus.OK);
    }
}
