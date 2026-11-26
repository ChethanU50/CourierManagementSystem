
package main;

import java.util.Scanner;
import java.util.ArrayList;

import model.Courier;
import service.CourierService;
import util.FileHandler;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CourierService service = new CourierService();

        // Load existing courier records from file
        ArrayList<Courier> savedCouriers = FileHandler.loadCouriers();
        service.loadCouriers(savedCouriers);

        System.out.println("======================================");
        System.out.println("       COURIER MANAGEMENT SYSTEM");
        System.out.println("======================================");

        // Admin Login
        System.out.println("\n========== ADMIN LOGIN ==========");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (!username.equals("admin") || !password.equals("admin123")) {

            System.out.println("\nInvalid Username or Password!");
            System.out.println("Access Denied!");

            sc.close();
            return;
        }

        System.out.println("\nLogin Successful!");
        System.out.println("Welcome Admin!");

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("          MAIN MENU");
            System.out.println("======================================");

            System.out.println("1. Add Courier");
            System.out.println("2. View All Couriers");
            System.out.println("3. Search Courier");
            System.out.println("4. Update Courier Status");
            System.out.println("5. Delete Courier");
            System.out.println("6. Exit");

            System.out.print("\nEnter Your Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                choice = 0;
                continue;
            }

            switch (choice) {

                // Add Courier
                case 1:

                    try {
                        System.out.println("\n========== ADD COURIER ==========");

                        System.out.print("Enter Courier ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Sender Name: ");
                        String sender = sc.nextLine();

                        System.out.print("Enter Receiver Name: ");
                        String receiver = sc.nextLine();

                        System.out.print("Enter Source: ");
                        String source = sc.nextLine();

                        System.out.print("Enter Destination: ");
                        String destination = sc.nextLine();

                        System.out.print("Enter Weight (kg): ");
                        double weight = Double.parseDouble(sc.nextLine());

                        if (weight <= 0) {
                            System.out.println("Weight must be greater than zero!");
                            break;
                        }

                        // Calculate courier charges
                        double charges = weight * 50;

                        String status = "Booked";

                        Courier courier = new Courier(
                                id,
                                sender,
                                receiver,
                                source,
                                destination,
                                weight,
                                charges,
                                status
                        );

                        service.addCourier(courier);

                        // Save records
                        FileHandler.saveCouriers(service.getCourierList());

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid input! Please enter valid numbers.");
                    }

                    break;

                // View All Couriers
                case 2:

                    System.out.println("\n========== COURIER DETAILS ==========");

                    service.viewAllCouriers();

                    break;

                // Search Courier
                case 3:

                    try {
                        System.out.println("\n========== SEARCH COURIER ==========");

                        System.out.print("Enter Courier ID: ");
                        int searchId = Integer.parseInt(sc.nextLine());

                        Courier result = service.searchCourier(searchId);

                        if (result != null) {
                            System.out.println("\nCourier Found!");
                            System.out.println(result);
                        } else {
                            System.out.println("Courier Not Found!");
                        }

                    } catch (NumberFormatException e) {

                        System.out.println("Please enter a valid Courier ID!");
                    }

                    break;

                // Update Courier Status
                case 4:

                    try {
                        System.out.println("\n========== UPDATE STATUS ==========");

                        System.out.print("Enter Courier ID: ");
                        int updateId = Integer.parseInt(sc.nextLine());

                        Courier existing = service.searchCourier(updateId);

                        if (existing == null) {
                            System.out.println("Courier Not Found!");
                            break;
                        }

                        System.out.println("\nSelect New Status:");
                        System.out.println("1. Booked");
                        System.out.println("2. In Transit");
                        System.out.println("3. Out For Delivery");
                        System.out.println("4. Delivered");

                        System.out.print("Enter Status Choice: ");

                        int statusChoice = Integer.parseInt(sc.nextLine());

                        
                        String newStatus = "";

                        switch (statusChoice) {

                            case 1:
                                newStatus = "Booked";
                                break;

                            case 2:
                                newStatus = "In Transit";
                                break;

                            case 3:
                                newStatus = "Out For Delivery";
                                break;

                            case 4:
                                newStatus = "Delivered";
                                break;

                            default:
                                System.out.println("Invalid Status Choice!");
                                break;
                        }

                        if (!newStatus.isEmpty()) {

                            service.updateCourierStatus(updateId, newStatus);

                            FileHandler.saveCouriers(service.getCourierList());
                    }


                    } catch (NumberFormatException e) {

                        System.out.println("Invalid input!");
                    }

                    break;

                // Delete Courier
                case 5:

                    try {
                        System.out.println("\n========== DELETE COURIER ==========");

                        System.out.print("Enter Courier ID: ");
                        int deleteId = Integer.parseInt(sc.nextLine());

                        Courier existing = service.searchCourier(deleteId);

                        if (existing == null) {
                            System.out.println("Courier Not Found!");
                            break;
                        }

                        System.out.print("Are you sure you want to delete? (yes/no): ");

                        String confirm = sc.nextLine();

                        if (confirm.equalsIgnoreCase("yes")) {

                            service.deleteCourier(deleteId);

                            FileHandler.saveCouriers(service.getCourierList());

                        } else {

                            System.out.println("Delete Cancelled!");
                        }

                    } catch (NumberFormatException e) {

                        System.out.println("Invalid Courier ID!");
                    }

                    break;

                // Exit
                case 6:

                    System.out.println("\nThank you for using");
                    System.out.println("COURIER MANAGEMENT SYSTEM!");
                    System.out.println("Application Closed.");

                    break;

                default:

                    System.out.println("Invalid Choice! Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
