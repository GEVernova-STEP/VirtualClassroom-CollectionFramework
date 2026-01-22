package org.example;

public class Main {
    static void main(String[] args) {
        Instructor instructor = new Instructor("I1", "Mr Mishra");

        Course javaCourse = instructor.createCourse("C1", "Java course", "Mon-Fri");

        instructor.addMaterialToCourse(javaCourse, "Basic PDF");
        instructor.addMaterialToCourse(javaCourse, "OOPs PDF");

        Student s1 = new Student("S1", "Ashutosh");
        Student s2 = new Student("S2", "Jay");

        s1.requestCourse(javaCourse);
        s2.requestCourse(javaCourse);

        instructor.approveEnrollmentRequest(javaCourse, s1);
        instructor.approveEnrollmentRequest(javaCourse, s2);
    }
}
