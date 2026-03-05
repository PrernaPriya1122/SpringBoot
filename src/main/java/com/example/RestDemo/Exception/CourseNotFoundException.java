package com.example.RestDemo.Exception;

public class CourseNotFoundException extends RuntimeException{

    public CourseNotFoundException(Long id)
    {
        super("course with given id" +id+ "not found");
    }
}
