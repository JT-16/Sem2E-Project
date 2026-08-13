package org.example;
/*
* Get the Document Builder
*Get the Document
* Normalize the xml structure
* Get all elements by the tag name
*/
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.print.PrintService;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;

public class StudentDOMParser {
    // Get the Document Builder
    DocumentBuilderFactory dbfactory = DocumentBuilderFactory.newInstance();

    {
        try {
            DocumentBuilder builder = dbfactory.newDocumentBuilder();

            // Get Document
            Document studentDocument = builder.parse(new File("student.xml"));

            // Normalize the xml structure
            studentDocument.getDocumentElement().normalize();

            // Get all elements by tag name
            Element rootElement = studentDocument.getDocumentElement();
            String studentId = rootElement.getAttribute("id");
           studentDocument.getElementsByTagName("name");
           studentDocument.getElementsByTagName("department");
           studentDocument.getElementsByTagName("category");
           studentDocument.getElementsByTagName("level");
           studentDocument.getElementsByTagName("graduationYear");
           studentDocument.getElementsByTagName("generatedTime");
           NodeList courseList =  studentDocument.getElementsByTagName("course");
           for( int i = 0; i < courseList.getLength(); i++ ) {
               Node course = courseList.item(i);
               if(course.getNodeType() == Node.ELEMENT_NODE) {
                   Element courseElement = (Element) course;
                   System.out.println("Course Code" + courseElement.getAttribute("code"));

                   NodeList courseDetails = course.getChildNodes();
                   for( int j = 0; j < courseDetails.getLength(); j++ ) {
                       Node courseDetail = courseDetails.item(j);
                       if(courseDetail.getNodeType() == Node.ELEMENT_NODE) {
                           Element courseDetailElement = (Element) courseDetail;
                           System.out.println("   " + courseDetailElement.getTagName() + ": " +  courseDetailElement.getAttribute("title"));
                           System.out.println("   " + courseDetailElement.getTagName() + ": " +  courseDetailElement.getAttribute("score"));

                       }
                   }
               }
           }
        } catch (ParserConfigurationException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SAXException e) {
            throw new RuntimeException(e);
        }
}
    }
