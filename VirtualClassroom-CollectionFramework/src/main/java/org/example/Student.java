package org.example;

import java.util.HashSet;
import java.util.Set;

public class Student {
    //Basic student details
    private String studentId;
    private String studentName;
    private Set<Course> enrolledCourses;

    //Constructor
    public Student(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.enrolledCourses = new HashSet<>();
    }

    //Getters
    public String getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public Set<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    //Method to create request to enroll in a course
    public void requestCourse(Course course)
    {
        course.requestEnrollment(this);
    }

    //Method to add course in student profile
    public void addCourse(Course course)
    {
        enrolledCourses.add(course);
    }
}
