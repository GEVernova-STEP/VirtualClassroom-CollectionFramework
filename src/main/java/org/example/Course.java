package org.example;

import java.util.*;

public class Course {
    //Basic course details
    private String courseId;
    private String courseName;
    private String schedule;
    private Instructor instructor;

    //Course material
    private List<String> materials;

    //Enrollment management
    private Set<Student> enrolledStudents;
    private Set<Student> enrollmentRequest;



    //Constructor
    public Course(String courseId, String courseName, String schedule, Instructor instructor) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.schedule = schedule;
        this.instructor = instructor;

        this.materials = new ArrayList<>();
        this.enrolledStudents = new HashSet<>();
        this.enrollmentRequest = new HashSet<>();
    }

    //Getters
    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getSchedule() {
        return schedule;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public List<String> getMaterials() {
        return materials;
    }

    public Set<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public Set<Student> getEnrollmentRequest() {
        return enrollmentRequest;
    }

    //Method to add materials
    public void addMaterial(String material)
    {
        materials.add(material);
        System.out.println(material + " added to the course " + courseName + " successfully.");
    }

    //Method to create an enrollment request
    public void requestEnrollment(Student student)
    {
        enrollmentRequest.add(student);
        System.out.println(student.getStudentName() + " requested enrollment in " + courseName);
    }

    //Method to approve enrollment request of student by instructor
    public void approveEnrollmentRequest(Student student)
    {

        if(enrollmentRequest.contains(student))
        {
            enrolledStudents.add(student);
            student.addCourse(this);
            enrollmentRequest.remove(student);
            System.out.println(student.getStudentName() + " Successfully enrolled in " + courseName);
        }
        else
        {
            System.out.println(student.getStudentName() + "has not created enrollment request for the course " + courseName + "yet.");
        }
    }



}
