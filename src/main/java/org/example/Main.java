package org.example;

public class Main {
    static void main(String[] args) {
        Instructor instructor = new Instructor("I1", "Mr Mishra");

        Course javaCourse = instructor.createCourse("C1", "Java course", "Mon-Fri");
        System.out.println();

        instructor.addMaterialToCourse(javaCourse, "Basic PDF");
        instructor.addMaterialToCourse(javaCourse, "OOPs PDF");
        System.out.println();

        Student s1 = new Student("S1", "Ashutosh");
        Student s2 = new Student("S2", "Jay");
        System.out.println();

        s1.requestCourse(javaCourse);
        s2.requestCourse(javaCourse);
        System.out.println();

        instructor.approveEnrollmentRequest(javaCourse, s1);
        instructor.approveEnrollmentRequest(javaCourse, s2);
        System.out.println();
    }
}
