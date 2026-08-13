package org.example;

public abstract class Person {

    protected String id;
    protected String name;
    protected String department;
    protected String category;


    public Person(String id, String name, String department, String category) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.category = category;
    }


    public Person() {
    }


    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getCategory() {
        return category;
    }

    public abstract void processResult();
}