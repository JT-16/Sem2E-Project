package org.example;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;

public class StudentReportThread implements Runnable {

    private final String xmlFilePath;
    private final String reportFilePath;

    public StudentReportThread(String xmlFilePath, String reportFilePath) {
        this.xmlFilePath = xmlFilePath;
        this.reportFilePath = reportFilePath;
    }

    @Override
    public void run() {
        System.out.println("[" + Thread.currentThread().getName() + "] Reading XML to generate report...");

        try {
            File xmlFile = new File(xmlFilePath);
            if (!xmlFile.exists()) {
                System.err.println("CRITICAL ERROR: Cannot find " + xmlFile.getAbsolutePath());
                return;
            }

            // 1. Configure DOM Factory & DISABLE DTD Validation/Loading to prevent crashes
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            dbFactory.setValidating(false);
            dbFactory.setNamespaceAware(true);
            dbFactory.setFeature("http://xml.org/sax/features/namespaces", false);
            dbFactory.setFeature("http://xml.org/sax/features/validation", false);
            dbFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);

            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            Element root = doc.getDocumentElement();

            // 2. Extract Data
            String studentId = root.getAttribute("id");
            String name = getTagValue(root, "name");
            String department = getTagValue(root, "department");
            String category = getTagValue(root, "category");
            String level = getTagValue(root, "level");
            String gradYear = getTagValue(root, "graduationYear");
            String genDateTime = getTagValue(root, "generatedDateTime");

            NodeList courseList = doc.getElementsByTagName("course");
            int totalCourses = courseList.getLength();
            int totalScore = 0;

            // 3. Write TXT Report File
            File reportFile = new File(reportFilePath);
            try (PrintWriter writer = new PrintWriter(new FileWriter(reportFile))) {
                writer.println("=================================================================");
                writer.println("                   OFFICIAL STUDENT REPORT                       ");
                writer.println("=================================================================");
                writer.println("Student ID        : " + studentId);
                writer.println("Full Name         : " + name);
                writer.println("Department        : " + department);
                writer.println("Academic Category : " + category);
                writer.println("Current Level     : " + level);
                writer.println("Graduation Year   : " + gradYear);
                writer.println("Generated Date    : " + genDateTime);
                writer.println("-----------------------------------------------------------------");
                writer.println(String.format("%-10s | %-28s | %-7s | %-5s", "CODE", "COURSE TITLE", "SCORE", "GRADE"));
                writer.println("-----------------------------------------------------------------");

                for (int i = 0; i < totalCourses; i++) {
                    Node node = courseList.item(i);
                    if (node.getNodeType() == Node.ELEMENT_NODE) {
                        Element course = (Element) node;
                        String code = course.getAttribute("code");
                        String title = getTagValue(course, "title");
                        int score = Integer.parseInt(getTagValue(course, "score"));

                        totalScore += score;
                        String grade = getLetterGrade(score);

                        writer.println(String.format("%-10s | %-28s | %-7d | %-5s", code, title, score, grade));
                    }
                }

                double average = totalCourses > 0 ? (double) totalScore / totalCourses : 0.0;

                writer.println("-----------------------------------------------------------------");
                writer.println("Total Courses Enrolled  : " + totalCourses);
                writer.println(String.format("Cumulative Average      : %.2f%%", average));
                writer.println("Academic Standing       : " + (average >= 40.0 ? "PASSED" : "FAILED"));
                writer.println("=================================================================");
            }

            System.out.println("[" + Thread.currentThread().getName() + "] Report Created Successfully!");
            System.out.println("    -> Saved at: " + reportFile.getAbsolutePath());

        } catch (Exception e) {
            System.err.println("[" + Thread.currentThread().getName() + "] ERROR in Report Generation:");
            e.printStackTrace();
        }
    }

    private String getTagValue(Element parent, String tagName) {
        NodeList list = parent.getElementsByTagName(tagName);
        if (list != null && list.getLength() > 0) {
            return list.item(0).getTextContent();
        }
        return "N/A";
    }

    private String getLetterGrade(int score) {
        if (score >= 70) return "A";
        if (score >= 60) return "B";
        if (score >= 50) return "C";
        if (score >= 45) return "D";
        if (score >= 40) return "E";
        return "F";
    }
}