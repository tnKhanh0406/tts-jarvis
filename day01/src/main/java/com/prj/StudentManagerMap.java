package com.prj;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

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

    public List<Student> filterStudentsByScore(double threshold) {
        return this.students.values().stream().filter(student -> student.getScore() > threshold).collect(Collectors.toList());
    }
}
