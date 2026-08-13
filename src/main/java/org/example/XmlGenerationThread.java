package org.example;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class XmlGenerationThread implements Runnable {

    private final String studentId;
    private final String fileName;

    public XmlGenerationThread(String studentId, String fileName) {
        this.studentId = studentId;
        this.fileName = fileName;
    }

    @Override
    public void run() {
        System.out.println("[" + Thread.currentThread().getName() + "] Starting XML generation...");

        try {
            // 1. Initialize DOM Builder
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.newDocument();

            // 2. Create Root Element <student id="...">
            Element student = doc.createElement("student");
            student.setAttribute("id", studentId);
            doc.appendChild(student);

            // 3. Add Top-Level Student Tags
            addTextTag(doc, student, "name", "Jethro Chuka");
            addTextTag(doc, student, "department", "Computer Science");
            addTextTag(doc, student, "category", "Direct Entry");
            addTextTag(doc, student, "level", "200");
            addTextTag(doc, student, "graduationYear", "2026");

            // Timestamp
            String currentDateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            addTextTag(doc, student, "generatedDateTime", currentDateTime);

            // 4. Create <courses> Container
            Element courses = doc.createElement("courses");
            student.appendChild(courses);

            // 5. Add Courses
            addCourse(doc, courses, "CSC303", "Database Systems", "80");
            addCourse(doc, courses, "CSC304", "Operating Systems", "83");
            addCourse(doc, courses, "CSC305", "Computer Networks", "81");
            addCourse(doc, courses, "CSC306", "Software Engineering", "83");
            addCourse(doc, courses, "CSC307", "Artificial Intelligence", "77");

            // 6. Configure Transformer
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();

            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.DOCTYPE_SYSTEM, "student.dtd");

            // 7. Write XML to File
            File outputFile = new File(fileName);
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(outputFile);
            transformer.transform(source, result);

            System.out.println("[" + Thread.currentThread().getName() + "] XML Created Successfully!");
            System.out.println("    -> Saved at: " + outputFile.getAbsolutePath());

        } catch (Exception e) {
            System.err.println("[" + Thread.currentThread().getName() + "] ERROR in XML Generation:");
            e.printStackTrace();
        }
    }

    private void addTextTag(Document doc, Element parent, String tagName, String textValue) {
        Element element = doc.createElement(tagName);
        element.setTextContent(textValue);
        parent.appendChild(element);
    }

    private void addCourse(Document doc, Element parent, String code, String title, String score) {
        Element course = doc.createElement("course");
        course.setAttribute("code", code);

        Element titleTag = doc.createElement("title");
        titleTag.setTextContent(title);
        course.appendChild(titleTag);

        Element scoreTag = doc.createElement("score");
        scoreTag.setTextContent(score);
        course.appendChild(scoreTag);

        parent.appendChild(course);
    }
}