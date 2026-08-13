package org.example;

public interface ResultProcessor{
        void processResult();

        // Method to calculate the average score across all courses
        double calculateAverageScore();

        // Method to determine overall pass/fail status
        boolean hasPassed();

}
