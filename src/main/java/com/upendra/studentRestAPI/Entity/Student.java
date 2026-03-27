package com.upendra.studentRestAPI.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rollno;
    @Column(name = "s_name")
    private String name;
    @Column(name = "s_percentage")
    private  float percentage;
    @Column(name = "s_branch")
    private String branch;

    public Student() {
    }

    public Student(String branch, String name, float percentage) {
        this.branch = branch;
        this.name = name;
        this.percentage = percentage;
    }

    public float getPercentage() {
        return percentage;
    }

    public void setPercentage(float percentage) {
        this.percentage = percentage;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    @Override
    public String toString() {
        return "Student{" +
                "Branch='" + branch + '\'' +
                ", Rollno=" + rollno +
                ", Name='" + name + '\'' +
                ", Percentage=" + percentage +
                '}';
    }
}
