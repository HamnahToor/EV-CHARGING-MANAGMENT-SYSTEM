package app;

import model.ChargingPort;
import model.ChargingStation;
import service.ChargingManager;
import model.Customer;
import model.ElectricVehicle;
import service.FileHandler;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ChargingStation station = new ChargingStation();
        ChargingManager manager = new ChargingManager(station);
        FileHandler.loadAll(manager, station);

        int MainChoice, Choice;

        do {
            System.out.println("\n===== EV CHARGING MANAGEMENT SYSTEM =====");
            System.out.println("1. Start Charging");
            System.out.println("2. Stop Charging");
            System.out.println("3. Make Payment");
            System.out.println("4. View All Sessions");
            System.out.println("5. View All Payments");
            System.out.println("6. Register Customer");
            System.out.println("7. Add Electric Vehicle");
            System.out.println("8. View All Customers");
            System.out.println("9. View Customer Vehicles");
            System.out.println("10. Exit");

            System.out.print("Enter Choice: ");
            MainChoice = sc.nextInt();
            if (MainChoice == 1) {
                try{
                System.out.println("Enter Total Vehicle Battery Capacity (KWH): ");
                double BatteryCapacity = sc.nextDouble();

                System.out.println("Enter Current Charging Percentage: ");
                double CurrentPercentage = sc.nextDouble();

                System.out.println("Enter Required Charging Percentage: ");
                double PercentageRequired = sc.nextDouble();

                    if (BatteryCapacity <= 0) {
                        throw new IllegalArgumentException("Battery capacity must be greater than zero.");
                    }

                    if (CurrentPercentage < 0 || CurrentPercentage >= 100) {
                        throw new IllegalArgumentException("Current percentage must be between 0 and 100.");
                    }

                    if (PercentageRequired <= CurrentPercentage ||
                            PercentageRequired > 100 ||
                            Double.isNaN(PercentageRequired) ||
                            Double.isInfinite(PercentageRequired)) {

                        throw new IllegalArgumentException(
                                "Required percentage must be greater than current percentage and at most 100."
                        );
                    }

                System.out.println("1. Slow Charging (AC)");
                System.out.println("2. Fast Charging (DC)");
                System.out.println("Enter Choice: ");
                Choice = sc.nextInt();
                if (Choice == 1) {
                    station.ShowSlowPorts(PercentageRequired, BatteryCapacity,CurrentPercentage);
                } else if (Choice == 2) {
                    station.ShowFastPorts(PercentageRequired, BatteryCapacity,CurrentPercentage);
                } else {
                    System.out.println("Invalid Choice");
                    continue;
                }

                System.out.println("\nEnter PortID: ");
                String PortID = sc.next().toUpperCase();

                ChargingPort P = station.GetPortByID(PortID);


                while (P == null || !P.IsAvailable() || (Choice == 1 && !P.GetType().equals("AC")) || (Choice == 2 && !P.GetType().equals("DC"))) {
                    if (P == null) {
                        System.out.println("Port Not Found");
                    } else if (!P.IsAvailable()) {
                        System.out.println("Port Not Available");
                    } else if (Choice == 1 && !P.GetType().equals("AC")) {
                        System.out.println("Please Select an AC Port");
                    } else if (Choice == 2 && !P.GetType().equals("DC")) {
                        System.out.println("Please Select a DC Port");
                    }
                    System.out.println("Enter PortID Again: ");

                    PortID = sc.next().toUpperCase();

                    P = station.GetPortByID(PortID);
                }

                System.out.println("\nSelected Port Details");
                P.Display(PercentageRequired, BatteryCapacity,CurrentPercentage,PercentageRequired-CurrentPercentage);

                System.out.println("Enter Session ID:");
                String SessionID = sc.next().toUpperCase();

                    manager.startSession(SessionID, PortID, BatteryCapacity, CurrentPercentage);                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Error: " + e.getMessage());
                }

            } else if (MainChoice == 2) {
                try{


                System.out.println("\nEnter Session ID: ");
                String SessionID = sc.next().toUpperCase();

                    System.out.println("Enter Final Battery Percentage: ");
                    double FinalPercentage = sc.nextDouble();

                    manager.endSession(SessionID, FinalPercentage);

                System.out.println("Session completed!");
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Error: " + e.getMessage());
                }

            } else if (MainChoice == 3) {
                try{


                System.out.println("\nEnter Session ID:");
                String SessionID = sc.next().toUpperCase();

                System.out.println("Enter Payment ID:");
                String PaymentID = sc.next().toUpperCase();

                System.out.println("Enter Payment Method (CASH/CARD):");
                String PaymentMethod = sc.next().toUpperCase();

                manager.createPayment(PaymentID, SessionID, PaymentMethod);

                manager.getPaymentByID(PaymentID).displayPayment();

                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Error: " + e.getMessage());
                }

            } else if (MainChoice == 4) {

                manager.displayAllSessions();

            } else if (MainChoice == 5) {

                manager.displayAllPayments();
            } else if (MainChoice == 6) {

                System.out.println("\n===== REGISTER CUSTOMER =====");

                System.out.print("Enter Customer ID: ");
                String customerID = sc.next();

                System.out.print("Enter Customer Name: ");
                String name = sc.next();

                System.out.print("Enter Email: ");
                String email = sc.next();

                System.out.print("Enter Phone Number: ");
                String phone = sc.next();

                if (Customer.register(customerID, name, email, phone)) {
                    System.out.println("Customer registered successfully!");
                } else {
                    System.out.println("Customer registration failed. Check details or duplicate ID.");
                }

            } else if (MainChoice == 7) {

                System.out.println("\n===== ADD ELECTRIC VEHICLE =====");

                System.out.print("Enter Vehicle ID: ");
                String vehicleID = sc.next();

                System.out.print("Enter Vehicle Model: ");
                String model = sc.next();

                System.out.print("Enter Registration Number: ");
                String regNo = sc.next();

                System.out.print("Enter Battery Capacity (KWH): ");
                double capacity = sc.nextDouble();

                System.out.print("Enter Owner Customer ID: ");
                String customerID = sc.next();

                if (ElectricVehicle.addVehicle(vehicleID, model, regNo, capacity, customerID)) {
                    System.out.println("Electric vehicle added successfully!");
                } else {
                    System.out.println("Vehicle registration failed. Check details, battery capacity, or owner ID.");
                }
            } else if (MainChoice == 8) {
                Customer.viewAll(); } else if (MainChoice == 9) {

                System.out.print("Enter Customer ID: ");
                String customerID = sc.next();

                ElectricVehicle.viewByCustomer(customerID);}
            else if (MainChoice == 10) {

                System.out.println("Thank You for Using EV Charging Station");
                FileHandler.saveAll(manager);
            }else {

                System.out.println("Invalid Choice");
            }

        } while (MainChoice != 10);
    }
}

