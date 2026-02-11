package com.jsp;

public class Person {

    private String name;
    private int id;
    private Company company;

    // Constructor Injection
    public Person(String name, int id, Company company) {
        this.name = name;
        this.id = id;
        this.company = company;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public Company getCompany() {
        return company;
    }
}
