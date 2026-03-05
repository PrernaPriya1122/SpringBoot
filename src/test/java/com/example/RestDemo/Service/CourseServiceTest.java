package com.example.RestDemo.Service;

import com.example.RestDemo.Entity.Course;
import com.example.RestDemo.Exception.CourseNotFoundException;
import com.example.RestDemo.Repository.CourseRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.util.Assert;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class CourseServiceTest {
    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseService courseService;

    @Test
    void testGetAllCourse()
    {
        Course c1=new Course(1L,"SpringBoot","Prerna",500.0);
        Course c2=new Course(2L,"Rest API","Suman",899.0);
        Mockito.when(courseRepository.findAll()).thenReturn(Arrays.asList(c1,c2));

        List<Course> result=courseService.getAllCourse();
        Assertions.assertEquals(2,result.size());
    }

    @Test
    void testGetCourseByIdFound()
    {
        Course c1=new Course(1L,"SpringBoot","Prerna",500.0);
        Mockito.when(courseRepository.findById(1L)).thenReturn(Optional.of(c1));
        Course result=courseService.getCourseByID(1L);
        Assertions.assertEquals("SpringBoot",result.getTitle());
    }

    @Test
    void testGetCourseByIdNotFound()
    {
        Mockito.when(courseRepository.findById(99L)).thenReturn(Optional.empty());
        Assertions.assertThrows(CourseNotFoundException.class,()->courseService.getCourseByID(99L));
    }

    @Test
    void testAddCourseDetails()
    {
        Course newCourse=new Course(null,"Kafka","Shivangi",567.0);
        Course savedCourse=new Course(1L,"kafka","Shivangi",567.0);
        Mockito.when(courseRepository.save(newCourse)).thenReturn(savedCourse);
       Course result= courseService.addCourseDetails(newCourse);
        Assertions.assertNotNull(result.getCourseId());
        Assertions.assertEquals("kafka",result.getTitle());
    }

    @Test
    void testUpdateCourseDetails()
    {
        Course existing=new Course(1L,"kafka","Shivangi",567.0);
        Course updatedCourse=new Course(1l,"Microservice","Shivangi",678.0);
        Mockito.when(courseRepository.findById(1L)).thenReturn(Optional.of(existing));
        Mockito.when(courseRepository.save(existing)).thenReturn(updatedCourse);
      Course result=  courseService.updateCourseDetails(updatedCourse,1L);
        Assertions.assertEquals("Microservice",result.getTitle());
        Assertions.assertEquals(678.0,result.getPrice());
    }

    @Test
    void testDeleteCourseDetailsSuccess()
    {
        Mockito.when(courseRepository.existsById(1L)).thenReturn(true);
        courseService.deleteCourseDetails(1L);
        Mockito.verify(courseRepository).deleteById(1L);
    }

    @Test
    void testDeleteCoursedetailsNotFound()
    {
        Mockito.when(courseRepository.existsById(99L)).thenReturn(false);
        Assertions.assertThrows(CourseNotFoundException.class,()->courseService.deleteCourseDetails(99L));
    }

}
