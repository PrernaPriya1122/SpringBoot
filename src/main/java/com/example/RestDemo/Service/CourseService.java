package com.example.RestDemo.Service;

import com.example.RestDemo.Entity.Course;
import com.example.RestDemo.Exception.CourseNotFoundException;
import com.example.RestDemo.Repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepository courseRepository;

    //get all course
    public List<Course> getAllCourse()
    {
      return  courseRepository.findAll();
    }

    //get course by courseId
    public Course getCourseByID(Long id)
    {
       return courseRepository.findById(id).orElseThrow(()->new CourseNotFoundException(id));
    }

    //add course details
    public Course addCourseDetails(Course course)
    {
        return courseRepository.save(course);
    }

    //update course details by id
    public Course updateCourseDetails(Course course, Long id) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));

        // Update only the fields you want
        existingCourse.setTitle(course.getTitle());
        existingCourse.setTrainer(course.getTrainer());
        existingCourse.setPrice(course.getPrice());

        return courseRepository.save(existingCourse);
    }

    //delete course details by id
    public void deleteCourseDetails(Long id)
    {
        if(!courseRepository.existsById(id))
        {
            throw new CourseNotFoundException(id);
        }
         courseRepository.deleteById(id);
    }
}
