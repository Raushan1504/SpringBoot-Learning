package com.example.demo.entity;

import jakarta.persistence.Entity;

@Entity
public class Student {



    private String name;
    private int age;
    private String email;
    private String RANO;
    private String Subject;
    private boolean iSdeleted;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRANO() {
        return RANO;
    }

    public void setRANO(String RANO) {
        this.RANO = RANO;
    }

    public String getSubject() {
        return Subject;
    }

    public void setSubject(String subject) {
        Subject = subject;
    }

    public boolean getiSdeleted() {
        return iSdeleted;
    }
    public void setiSdeleted(boolean iSdeleted) {
        this.iSdeleted = iSdeleted;
    }
}
