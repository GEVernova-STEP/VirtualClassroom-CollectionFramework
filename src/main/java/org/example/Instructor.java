package org.example;

import java.util.ArrayList;
import java.util.List;

public class Instructor {
    private String instructorId;
    private String instructorName;
    private List<Course> courses;

    //Constructor
    public Instructor(String instructorId, String instructorName) {
        this.instructorId = instructorId;
        this.instructorName = instructorName;
        this.courses = new ArrayList<>();
    }

    //Getters
    public String getInstructorId() {
        return instructorId;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public String getInstructorNameName() {
        return instructorName;
    }

    //Method to create course
    public Course createCourse(String courseId, String courseName, String schedule)
    {
        Course course = new Course(courseId, courseName, schedule, this);
        courses.add(course);
        System.out.println("Course created: " + courseName + " by " + instructorName + " successfully.");
        return  course;
    }

    //Method to add material to the course
    public void addMaterialToCourse(Course course, String material)
    {
        course.addMaterial(material);
    }

    //Method to approve student's enrollment request
    public void approveEnrollmentRequest(Course course, Student student)
    {
        course.approveEnrollmentRequest(student);
    }
}
