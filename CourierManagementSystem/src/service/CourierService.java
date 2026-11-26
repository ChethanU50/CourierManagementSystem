package service;

import java.util.ArrayList;
import model.Courier;

public class CourierService {

    // Stores all courier records
    private ArrayList<Courier> courierList;

    // Constructor
    public CourierService() {
        courierList = new ArrayList<>();
    }

    // Add new courier
    public void addCourier(Courier courier) {

        // Check duplicate courier ID
        for (Courier c : courierList) {
            if (c.getCourierId() == courier.getCourierId()) {
                System.out.println("Courier ID already exists!");
                return;
            }
        }

        courierList.add(courier);
        System.out.println("Courier added successfully!");
    }

    // Display all couriers
    public void viewAllCouriers() {

        if (courierList.isEmpty()) {
            System.out.println("No courier records found!");
            return;
        }

        System.out.println("\n===== ALL COURIER DETAILS =====");

        for (Courier courier : courierList) {
            System.out.println(courier);
        }
    }

    // Search courier by ID
    public Courier searchCourier(int courierId) {

        for (Courier courier : courierList) {

            if (courier.getCourierId() == courierId) {
                return courier;
            }
        }

        return null;
    }

    // Update courier status
    public void updateCourierStatus(int courierId, String newStatus) {

        Courier courier = searchCourier(courierId);

        if (courier != null) {

            courier.setStatus(newStatus);

            System.out.println("Courier status updated successfully!");

        } else {

            System.out.println("Courier not found!");
        }
    }

    // Delete courier
    public void deleteCourier(int courierId) {

        Courier courier = searchCourier(courierId);

        if (courier != null) {

            courierList.remove(courier);

            System.out.println("Courier deleted successfully!");

        } else {

            System.out.println("Courier not found!");
        }
    }

    // Return courier list
    public ArrayList<Courier> getCourierList() {
        return courierList;
    }

    // Load courier records into ArrayList
    public void loadCouriers(ArrayList<Courier> couriers) {
        courierList = couriers;
    }
}
