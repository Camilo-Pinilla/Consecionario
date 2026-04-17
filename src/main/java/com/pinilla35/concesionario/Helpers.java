package com.pinilla35.concesionario;

public class Helpers {

    private Customer customer;

    public Helpers(Customer customer) {
        this.customer = customer;
    }

    public Customer login(int identification, String pass) {
        for (Customer c : customer.getCustomersList()) {
            if (c.getIdentification() == identification && c.getPass().equals(pass)) {
                return c;
            }
        }
        return null;
    }
}
