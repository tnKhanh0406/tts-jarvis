package com.prj;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private final List<Student> students = new ArrayList<>();

    public void add(Student student) {
        this.students.add(student);
    }

    public boolean removeStudent(String id) {
        Student studentToRemove = null;
        for (Student student : this.students) {
            if (student.getId().equals(id)) {
                studentToRemove = student;
                break;
            }
        }
        if (studentToRemove != null) {
            this.students.remove(studentToRemove);
            return true;
        } else {
            return false;
        }
    }

    public List<Student> getStudentsByName(String name) {
        List<Student> students = new ArrayList<>();
        for (Student student : this.students) {
            if (student.getName().contains(name)) {
                students.add(student);
            }
        }
        return students;
    }

    public List<Student> getStudents() {
        return this.students;
    }

    public void printAllStudents() {
        for (Student student : this.students) {
            System.out.println(student);
        }
    }
}
