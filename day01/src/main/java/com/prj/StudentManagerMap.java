package com.prj;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class StudentManagerMap {
    private final HashMap<String, Student> students = new HashMap<>();

    public void add(Student student) {
        this.students.put(student.getId(), student);
    }

    public boolean removeStudent(String id) {
        if (this.students.containsKey(id)) {
            this.students.remove(id);
            return true;
        } else {
            return false;
        }
    }

    public List<Student> getStudentsByName(String name) {
        List<Student> result = new ArrayList<>();
        for (Student student : this.students.values()) {
            if (student.getName().contains(name)) {
                result.add(student);
            }
        }
        return result;
    }

    public void printAllStudents() {
        for (Student student : this.students.values()) {
            System.out.println(student);
        }
    }
}
