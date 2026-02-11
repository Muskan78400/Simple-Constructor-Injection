package com.jsp;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                new ClassPathXmlApplicationContext("config.xml");

        Person person = (Person) context.getBean("person");

        System.out.println("Name: " + person.getName());
        System.out.println("ID: " + person.getId());
        System.out.println("Company: " + person.getCompany().getCompanyName());
        System.out.println("Location: " + person.getCompany().getLocation());

        context.close();
        System.out.println("Container closed");
    }
}
