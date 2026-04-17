package com.pinilla35.concesionario;

import java.util.*;

public class Customer {

    private int id, identification, age;
    private String name, lastName, email, pass;

    ArrayList<Customer> customersList = new ArrayList<>();    

    public int getId() {
        return id;
    }

    public int getIdentification() {
        return identification;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPass() {
        return pass;
    }

    public void addCustomer(int id, int identification, String name, String lastName, int age, String email, String pass) {
        Customer newCustomer = new Customer();
        newCustomer.id = id;
        newCustomer.identification = identification;
        newCustomer.name = name;
        newCustomer.lastName = lastName;
        newCustomer.age = age;
        newCustomer.email = email;
        newCustomer.pass = pass;
        customersList.add(newCustomer);
    }

    public ArrayList<Customer> getCustomersList() {
        return customersList;
    }
}
