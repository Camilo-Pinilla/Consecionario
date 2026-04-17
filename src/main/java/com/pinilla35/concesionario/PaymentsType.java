package com.pinilla35.concesionario;

import java.util.*;

public class PaymentsType {

    private int id;
    private String description, cardNumber;
    private double cashAmount;

    ArrayList<PaymentsType> paymentsTypeList = new ArrayList<>();

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public double getCashAmount() {
        return cashAmount;
    }

    public void addCardPayment(int id, String cardNumber) {
        PaymentsType newPayment = new PaymentsType();
        newPayment.id = id;
        newPayment.description = "Tarjeta";
        newPayment.cardNumber = cardNumber;
        newPayment.cashAmount = 0;
        paymentsTypeList.add(newPayment);
    }

    public void addCashPayment(int id, double cashAmount) {
        PaymentsType newPayment = new PaymentsType();
        newPayment.id = id;
        newPayment.description = "Efectivo";
        newPayment.cardNumber = "";
        newPayment.cashAmount = cashAmount;
        paymentsTypeList.add(newPayment);
    }

    public void addMixedPayment(int id, String cardNumber, double cashAmount) {
        PaymentsType newPayment = new PaymentsType();
        newPayment.id = id;
        newPayment.description = "Mixto";
        newPayment.cardNumber = cardNumber;
        newPayment.cashAmount = cashAmount;
        paymentsTypeList.add(newPayment);
    }

    public ArrayList<PaymentsType> getPaymentsTypeList() {
        return paymentsTypeList;
    }

    public PaymentsType getPaymentDataById(int idPaymentType) {
        for (PaymentsType p : getPaymentsTypeList()) {
            if (p.getId() == idPaymentType) {
                return p;
            }
        }
        return null;
    }
}
