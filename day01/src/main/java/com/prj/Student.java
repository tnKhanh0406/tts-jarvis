package com.prj;

public class Student {
    private String id;
    private String name;
    private double score;

    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public String getId() {return this.id;}
    public String getName() {return this.name;}
    public double getScore() {return this.score;}

    public String toString() {
        return "Student{id='" + this.id + "', name='" + this.name + "', score=" + this.score + "}";
    }
}
