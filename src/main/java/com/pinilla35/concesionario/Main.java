package com.pinilla35.concesionario;

public class Main {

    public static void main(String[] args) {
        Customer customer = new Customer();
        Helpers helpers = new Helpers(customer);
        Vehicle vehicle = new Vehicle();
        Vehicle dataVehicle;
        Customer responseLogin;

        customer.addCustomer(1, 1023370916, "Angel", "Barrera", 20, "angel.barrera@gmail.com", "AngelB1");
        customer.addCustomer(2, 1045678234, "Laura", "Gómez", 25, "laura.gomez@gmail.com", "LauraG2");
        customer.addCustomer(3, 1098765432, "Carlos", "Ruiz", 30, "carlos.ruiz@gmail.com", "CarlosR3");
        customer.addCustomer(4, 1011223344, "María", "Torres", 22, "maria.torres@gmail.com", "MariaT4");
        customer.addCustomer(5, 1055443322, "Andrés", "Morales", 28, "andres.morales@gmail.com", "AndresM5");
        customer.addCustomer(6, 1077889900, "Michel", "Castillo", 24, "valeria.castro@gmail.com", "ValeriaC6");
        customer.addCustomer(7, 1033221100, "Felipe", "Hernández", 35, "felipe.hdez@gmail.com", "FelipeH7");
        customer.addCustomer(8, 1066554433, "Carmen", "Jiménez", 27, "sofia.jimenez@gmail.com", "SofiaJ8");
        customer.addCustomer(9, 1099887766, "Diego", "Ramírez", 32, "diego.ramirez@gmail.com", "DiegoR9");
        customer.addCustomer(10, 1022334455, "Camila", "Vargas", 21, "camila.vargas@gmail.com", "CamilaV10");

        do {
            responseLogin = helpers.login(1023370916, "AngelB1");
            if (responseLogin == null) {
                System.out.println("Usuario y/o contraseña no valido. Vuelva a intentarlo.");
            }

        } while (responseLogin == null);

        System.out.println("------------------------------------------");
        System.out.println("Inicio de sesion exitoso!");
        System.out.println("------------------------------------------");

        vehicle.addVehicle(1, "ABC123", "Mazda", "CX-5", 3, 89900000.0);
        vehicle.addVehicle(2, "DEF456", "Toyota", "Corolla", 5, 75000000.0);
        vehicle.addVehicle(3, "GHI789", "Chevrolet", "Onix", 8, 62000000.0);
        vehicle.addVehicle(4, "JKL012", "Renault", "Sandero", 2, 58500000.0);
        vehicle.addVehicle(5, "MNO345", "Ford", "Territory", 4, 95000000.0);
        vehicle.addVehicle(6, "PQR678", "Nissan", "Kicks", 6, 72000000.0);
        vehicle.addVehicle(7, "STU901", "Kia", "Sportage", 1, 98000000.0);
        vehicle.addVehicle(8, "VWX234", "Hyundai", "Tucson", 3, 102000000.0);
        vehicle.addVehicle(9, "YZA567", "Honda", "HR-V", 7, 88000000.0);
        vehicle.addVehicle(10, "BCD890", "Suzuki", "Vitara", 2, 79000000.0);

        dataVehicle = vehicle.findByPlate("ABC123");
        dataVehicle = vehicle.findByModel("Onix");
        dataVehicle = vehicle.findByBrand("Nissan");
        dataVehicle = vehicle.getLastVehicle();

        System.out.println("dataVehicle: " + dataVehicle.getModel());

        PaymentsType payments = new PaymentsType();

        payments.addCardPayment(1, "4111111111111111");
        payments.addCashPayment(2, 75000000.0);
        payments.addMixedPayment(3, "4111111111111111", 30000000.0);

        PaymentsType p = payments.getPaymentDataById(3);
        System.out.println(p.getDescription());

        System.out.println(vehicle.findByPlate("ABC123").getAvailability()); // → 3
        vehicle.putAvailability(1);
        System.out.println(vehicle.findByPlate("ABC123").getAvailability());
    }
}
