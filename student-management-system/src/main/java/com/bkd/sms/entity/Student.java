package com.bkd.sms.entity;

import jakarta.persistence.*;

@Entity
@Table(name="students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private  int id;

    @Column(name="name",nullable = false)
   private String name;

    @Column(nullable = false)
    private String email;

    @Column(name="gpa",nullable=false)
    private double gpa;


    public Student(){}

    public Student(int id, String name, String email, double gpa){
        this.id=id;
        this.name=name;
        this.email=email;
        this.gpa=gpa;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString(){
        return "id:"+id+" name:"+name+" gpa:"+gpa;
    }

}
