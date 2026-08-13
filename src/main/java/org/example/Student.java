package org.example;

public class Student extends Person implements ResultProcessor {
    private int level;
    private int graduationYear;

    public Student(String id, String name, String department, String category, int level, int graduationYear) {

        super(id, name, department, category);


        this.level = level;
        this.graduationYear = graduationYear;
    }


    @Override
    public void processResult() {
        System.out.println("Processing results for " + name + " (" + id + ") - Level " + level);
    }

    @Override
    public double calculateAverageScore() {
        return 0;
    }

    @Override
    public boolean hasPassed() {
        return false;
    }


    public int getLevel() {
        return level;
    }

    public int getGraduationYear() {
        return graduationYear;
    }
}