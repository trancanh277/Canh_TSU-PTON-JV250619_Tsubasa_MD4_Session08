package com.example.md4_session08.service;

import com.example.md4_session08.model.dto.request.CourseDTO;
import com.example.md4_session08.model.entity.Course;
import com.example.md4_session08.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    public Page<Course> getAllCourses(Pageable pageable){
        return courseRepository.findAll(pageable);
    }
    public Course addCourse(CourseDTO courseDTO){
        Course course = convertCourseDTOToCourse(courseDTO);
       try{
           return courseRepository.save(course);
       }catch (Exception e) {
           e.printStackTrace();
              return null;
       }
    }
    public Course getCourseById(Long id){
        return courseRepository.findById(id).orElse(null);
    }

    public Course uppdateCourse(Long id, CourseDTO courseDTO){
        Course oldCourse = getCourseById(id);
        if(oldCourse == null){
            return null;
        }else {
            Course newCourse = convertCourseDTOToCourse(courseDTO);
            newCourse.setId(id);
            try{
                return courseRepository.save(newCourse);
            }catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public boolean deleteCourse(Long id){
        Course course = getCourseById(id);
        if(course == null){
            return false;
        }else {
            try{
                courseRepository.deleteById(id);
                return true;
            }catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }
    public Course convertCourseDTOToCourse(CourseDTO courseDTO){
        return Course.builder()
                .courseName(courseDTO.getCourseName())
                .duration(courseDTO.getDuration())
                .description(courseDTO.getDescription())
                .build();
    }
}
