
package com.student;

import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {

        if (searchStudent(student.getStudentId()) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student student : students) {
            student.displayDetails();
        }
    }

    public Student searchStudent(int id) {

        for (Student student : students) {
            if (student.getStudentId() == id) {
                return student;
            }
        }

        return null;
    }

    public void updateStudent(int id, String name, String email,
                              String department, int age) {

        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        student.setName(name);
        student.setEmail(email);
        student.setDepartment(department);
        student.setAge(age);

        System.out.println("Student updated successfully!");
    }

    public void deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        students.remove(student);
        System.out.println("Student deleted successfully!");
    }

    // New method added by Developer 1
    public void countStudents() {
        System.out.println("Total number of students: " + students.size());
    }

    // New method added by Developer 2
    public void displayStudentsByDepartment(String department) {

        boolean found = false;

        for (Student student : students) {

            if (student.getDepartment().equalsIgnoreCase(department)) {
                student.displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students found in this department!");
        }
    }
}
