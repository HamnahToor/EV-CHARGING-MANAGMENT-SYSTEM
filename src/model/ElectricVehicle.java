package model;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ElectricVehicle {

    private String vehicleId;
    private String model;
    private String registrationNumber;
    private double batteryCapacity;
    private Customer owner;

    public ElectricVehicle() {

    }

    public ElectricVehicle(String vehicleId, String model, String registrationNumber,
                           double batteryCapacity, Customer owner) {
        this.vehicleId = vehicleId;
        this.model = model;
        this.registrationNumber = registrationNumber;
        this.batteryCapacity = batteryCapacity;
        this.owner = owner;
    }


    public String getVehicleId() {
        return vehicleId;
    }

    public String getModel() {
        return model;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public double getBatteryCapacity() {
        return batteryCapacity;
    }

    public Customer getOwner() {
        return owner;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setRegistrationNumber(String number) {
        this.registrationNumber = number;
    }

    public void setBatteryCapacity(double capacity) {
        this.batteryCapacity = capacity;
    }

    public void setOwner(Customer owner) {
        this.owner = owner;
    }

    public void displayDetails() {
        System.out.println("ID: " + vehicleId + "| Model: " + model + " | Reg No: " + registrationNumber + " | Battery: " + batteryCapacity
                + " kWh| Owner: " + owner.getName());
    }

    private static final ArrayList<ElectricVehicle> vehicles = new ArrayList<>();

    private static boolean isValid(String value) {
        return value != null && !value.trim().isEmpty() && !value.contains("|");
    }

    public static ElectricVehicle findById(String id) {
        for (ElectricVehicle v : vehicles) {
            if (v.vehicleId.equalsIgnoreCase(id)) {
                return v;
            }
        }
        return null;
    }

    public static boolean addVehicle(String id, String model, String regNo,
                                     double capacity, String customerId) {

        Customer owner = Customer.findById(customerId);
        if (owner == null || !isValid(id) || !isValid(model) || !isValid(regNo)
                || capacity <= 0 || findById(id) != null) {
            return false;
        }
        vehicles.add(new ElectricVehicle(id, model, regNo, capacity, owner));
        return true;
    }

    public static void viewByCustomer(String customerId) {
        boolean found = false;
        for (ElectricVehicle v : vehicles) {
            if (v.owner.getCustomerId().equalsIgnoreCase(customerId)) {
                v.displayDetails();
                found = true;
            }
        }
  if   (!found) {
        System.out.println("No vehicles found for this customer.");
        }
                }

public static boolean update(String id, String model, String regNo, double capacity) {
    ElectricVehicle v = findById(id);
    if (v == null || !isValid(model) ||!isValid(regNo) ||capacity <= 0) {
           return false;
    }
        v.setModel(model);
        v.setRegistrationNumber(regNo);
        v.setBatteryCapacity(capacity);
          return true;
}
private static final String FILE_NAME = "data/vehicles.txt";

    public static void saveToFile() {

        try (BufferedWriter out = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (ElectricVehicle v : vehicles) {

                out.write(v.vehicleId + "|" + v.model + "|" +
                        v.registrationNumber + "|" + v.batteryCapacity +
                        "|" + v.owner.getCustomerId());

                out.newLine();
            }

        } catch (IOException e) {
            System.out.println("Could not save vehicles: " + e.getMessage());
        }
}
public static void loadFromFile() {
    File file = new File(FILE_NAME);
    if (!file.exists()) {
        return;
    }
    vehicles.clear();
    try (BufferedReader in = new BufferedReader(new FileReader(file))) {
        String line;

        while ((line = in.readLine())!= null) {

            String[] p = line.split  ("\\|");
            if (p.length == 5) {

                addVehicle(p[0], p[1],p[2], Double.parseDouble(p[3]), p[4]);
            }
        }
    } catch (IOException | NumberFormatException e) {
        System.out.println("Could not load vehicles: " + e.getMessage());
    }
}}




