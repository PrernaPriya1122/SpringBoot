package com.example.RestDemo.Controller;

import com.example.RestDemo.Entity.Course;
import com.example.RestDemo.Service.CourseService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class CourseControllerTest {

    @Mock
    CourseService courseService;

    @InjectMocks
    CourseController courseController;

    @Test
    void testGetAllCourses()
    {
        Course c1=new Course(1L,"SpringBoot","Prerna",567.0);
        Course c2=new Course(2L,"Kafka","Suman",786.0);
        Mockito.when(courseService.getAllCourse()).thenReturn(Arrays.asList(c1,c2));
       List<Course> result=courseController.getAllCourse(c1);
        Assertions.assertEquals(2,result.size());

    }

    @Test
    void testCourseById()
    {
        Course c1=new Course(1L,"SpringBoot","Prerna",567.0);
        Mockito.when(courseService.getCourseByID(1L)).thenReturn(c1);
       Course result= courseController.getCourseById(1L);
       Assertions.assertEquals("SpringBoot",result.getTitle());
    }

    @Test
    void testAddCourseDetails()
    {
        Course course=new Course(1L,"Kafka","Prerna",786.0);
        Mockito.when(courseService.addCourseDetails(course)).thenReturn(course);
      ResponseEntity<Course> response= courseController.addCourseDetails(course);
      Assertions.assertEquals(HttpStatus.OK,response.getStatusCode());
      Assertions.assertEquals("Kafka",response.getBody().getTitle());
    }

    @Test
    void testUpdateCourseDetails()
    {
        Course updatedCourse=new Course(1L,"Docker","Suman",643.9);
        Mockito.when(courseService.updateCourseDetails(updatedCourse,1L))
                .thenReturn(updatedCourse);
        ResponseEntity<Course> response=courseController
                .updateCourseDetails(updatedCourse,1L);
        Assertions.assertEquals(HttpStatus.OK,response.getStatusCode());
        Assertions.assertEquals("Docker",response.getBody().getTitle());

    }

    @Test
    void testDeleteCourseDetails()
    {
      ResponseEntity<Void> response= courseController.deleteCourseDetails(1L);
      Assertions.assertEquals(HttpStatus.NO_CONTENT,response.getStatusCode());
    }
}
