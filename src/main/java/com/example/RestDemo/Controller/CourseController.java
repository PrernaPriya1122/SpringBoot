package com.example.RestDemo.Controller;

import com.example.RestDemo.Entity.Course;
import com.example.RestDemo.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {
    @Autowired
    CourseService courseService;
    //api to get all coursedetails
    @GetMapping
    public List<Course> getAllCourse(@RequestBody Course course)
    {
      return  courseService.getAllCourse();
    }

    //api to get coursedetails by id
    @GetMapping("{id}")
    public Course getCourseById(@PathVariable Long id)
    {
       return courseService.getCourseByID(id);
    }

    //api to add courseDetails
    @PostMapping
    public ResponseEntity<Course> addCourseDetails(@RequestBody Course course)
    {
        Course savedCourse=courseService.addCourseDetails(course);
        return new ResponseEntity<>(savedCourse, HttpStatus.OK);
    }

    //api to update courseDetails
    @PutMapping("/update/{id}")
    public ResponseEntity<Course> updateCourseDetails(@RequestBody Course course, @PathVariable Long id)
    {
        Course updatedCourse=courseService.updateCourseDetails(course,id);
        return new ResponseEntity<>(updatedCourse,HttpStatus.OK);
    }

    //api to delete coursedetails
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCourseDetails(@PathVariable Long id)
    {
          courseService.deleteCourseDetails(id);
          return ResponseEntity.noContent().build();
    }


}
