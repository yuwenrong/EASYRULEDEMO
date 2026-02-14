package com.example.easyruledemo.model;

public class User {
    private String name;
    private int age;
    private boolean active;
    private double score;
    private String level;

    public User(String name, int age, boolean active, double score) {
        this.name = name;
        this.age = age;
        this.active = active;
        this.score = score;
    }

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

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", active=" + active +
                ", score=" + score +
                ", level='" + level + '\'' +
                '}';
    }
}