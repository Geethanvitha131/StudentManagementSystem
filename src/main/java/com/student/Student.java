
package com.student;

public class Student {

    private int studentId;
    private String name;
    private String email;
    private String department;
    private int age;

    public Student(int studentId, String name, String email,
                   String department, int age) {

        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.age = age;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Department: " + department);
        System.out.println("Age: " + age);
        System.out.println("-------------------------");
    }
}
