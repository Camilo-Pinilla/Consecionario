package com.pinilla35.concesionario;

import java.util.*;

public class Vehicle {

    private int id, availability;
    private String plate, brand, model;
    private double price;

    ArrayList<Vehicle> vehiclesList = new ArrayList<>();
    Stack<Vehicle> vehiclesStack = new Stack<>();

    public int getId() {
        return id;
    }

    public int getAvailability() {
        return availability;
    }

    public String getPlate() {
        return plate;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    public void addVehicle(int id, String plate, String brand, String model, int availability, double price) {
        Vehicle newVehicle = new Vehicle();
        newVehicle.id = id;
        newVehicle.plate = plate;
        newVehicle.brand = brand;
        newVehicle.model = model;
        newVehicle.availability = availability;
        newVehicle.price = price;
        vehiclesList.add(newVehicle);
        vehiclesStack.push(newVehicle);
    }

    public ArrayList<Vehicle> getVehicleList() {
        return vehiclesList;
    }

    public Vehicle findByPlate(String plate) {
        for (Vehicle v : getVehicleList()) {
            if (v.getPlate().equals(plate)) {
                return v;
            }
        }
        return null;
    }

    public Vehicle findByModel(String model) {
        for (Vehicle v : getVehicleList()) {
            if (v.getModel().equals(model)) {
                return v;
            }
        }
        return null;
    }

    public Vehicle findByBrand(String brand) {
        for (Vehicle v : getVehicleList()) {
            if (v.getBrand().equals(brand)) {
                return v;
            }
        }
        return null;
    }

    public Vehicle getLastVehicle() {
        if (!vehiclesStack.isEmpty()) {
            return vehiclesStack.peek();
        }
        return null;
    }

    public void putAvailability(int idVehicle) {
        for (Vehicle v : getVehicleList()) {
            if (v.getId() == idVehicle) {
                if (v.availability > 0) {
                    v.availability = v.availability - 1;
                }
            }
        }
    }
}
