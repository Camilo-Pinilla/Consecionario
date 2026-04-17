package com.pinilla35.concesionario;

import java.util.*;

public class Purchase {

    private int id, idCustomer, idVehicle, idPaymentType;

    ArrayList<Purchase> buysList = new ArrayList<>();

    public int getIdCustomer() {
        return idCustomer;
    }

    public int getIdVehicle() {
        return idVehicle;
    }

    public int getIdPaymentType() {
        return idPaymentType;
    }

    public void addBuy(int id, int idCustomer, int idVehicle, int idPaymentType) {
        Purchase newBuy = new Purchase();
        newBuy.id = id;
        newBuy.idCustomer = idCustomer;
        newBuy.idVehicle = idVehicle;
        newBuy.idPaymentType = idPaymentType;
        buysList.add(newBuy);
    }

    public ArrayList<Purchase> getPurchaseList() {
        return buysList;
    }
}
