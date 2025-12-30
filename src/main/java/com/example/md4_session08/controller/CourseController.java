package com.example.md4_session08.controller;

import com.example.md4_session08.model.dto.request.CourseDTO;
import com.example.md4_session08.model.entity.Course;
import com.example.md4_session08.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/courses")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @GetMapping


    public ResponseEntity<Page<Course>> getAllCourses(@RequestParam(name = "page", defaultValue = "0") int page,
                                                      @RequestParam(name = "size", defaultValue = "5") int size) {
        return new ResponseEntity<>(courseService.getAllCourses(PageRequest.of(page, size)), HttpStatus.OK);
    }
    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody CourseDTO courseDTO){
        Course course = courseService.addCourse(courseDTO);
        if(course == null){
            return new ResponseEntity<>("Add course failed !", HttpStatus.BAD_REQUEST);
        }else {
            return new ResponseEntity<>(course, HttpStatus.CREATED);
        }
    }
    @PutMapping("/edit/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Long id, @RequestBody CourseDTO courseDTO) {
        Course course = courseService.uppdateCourse(id, courseDTO);
        if (course == null) {
            return new ResponseEntity<>("Course not found , update failed !", HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>(course, HttpStatus.OK);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        boolean isDeleted = courseService.deleteCourse(id);
        if (isDeleted) {
            return new ResponseEntity<>("Delete course successfully !", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Course not found , delete failed !", HttpStatus.BAD_REQUEST);
        }
    }
}
