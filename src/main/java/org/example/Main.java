package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Student ID");
        String studentId = scanner.nextLine().trim();
        if (studentId.isEmpty()) {
            studentId = "123";
        }

        String xmlFileName = "student.xml";
        String txtFileName = "StudentReport.txt";

        System.out.println("\n--- Step 1: Running XML Generation Thread ---");
        XmlGenerationThread xmlTask = new XmlGenerationThread(studentId, xmlFileName);
        Thread xmlThread = new Thread(xmlTask, "XML-Generator-Thread");
        xmlThread.start();

        try {
            xmlThread.join(); // Pause until XML finishes writing
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n--- Step 2: Running Student Report Thread ---");
        StudentReportThread reportTask = new StudentReportThread(xmlFileName, txtFileName);
        Thread reportThread = new Thread(reportTask, "Report-Writer-Thread");
        reportThread.start();

        try {
            reportThread.join(); // Pause until Report finishes writing
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n>>> PIPELINE FINISHED!");
        scanner.close();
    }
}