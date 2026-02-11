package com.jsp;

public class Company {
    private String companyName;
    private String location;

    public Company(String companyName, String location) {
        this.companyName = companyName;
        this.location = location;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getLocation() {
        return location;
    }
}
