
package com.studentmanagement.model;

public class Student {

    private int studentId;
    private String name;
    private String department;
    private int age;
    private String email;

    public Student(int studentId, String name,
                   String department, int age, String email) {

        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.age = age;
        this.email = email;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }
}
