package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Customer {

    private String customerId;
    private String name;
    private String email;
    private String phoneNumber;

    public Customer() {
    }

    public Customer(String customerId, String name, String email, String phoneNumber) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void displayDetails() {
        System.out.println("ID: " + customerId + " | Name: " + name
                + " | Email: " + email + " | Phone: " + phoneNumber);
    }

    private static final ArrayList<Customer> customers = new ArrayList<>();

    private static boolean isValid(String value) {
        return value != null && !value.trim().isEmpty() && !value.contains("|");
    }

    public static Customer findById(String id) {
        for (Customer c : customers) {
            if (c.customerId.equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public static boolean register(String id, String name, String email, String phone) {
        if (!isValid(id) || !isValid(name) || !isValid(email) || !isValid(phone)
                || findById(id) != null) {
            return false;
        }
        customers.add(new Customer(id, name, email, phone));
        return true;
    }


    public static void viewAll() {
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
        }
        for (Customer c : customers) {
            c.displayDetails();
        }
    }

    public static boolean update(String id, String name, String email, String phone) {
        Customer c = findById(id);
        if (c == null || !isValid(name) || !isValid(email) || !isValid(phone)) {
            return false;
        }
        c.setName(name);
        c.setEmail(email);
        c.setPhoneNumber(phone);
        return true;
    }

private static final String FILE_NAME = "data/customers.txt";

    public static void saveToFile() {
        try (BufferedWriter out = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Customer c : customers) {

                out.write(c.customerId + "|" + c.name + "|" +
                        c.email + "|" + c.phoneNumber);

                out.newLine();
            }

        } catch (IOException e) {
            System.out.println("Could not save customers: " + e.getMessage());
        }
}
public static void loadFromFile() {
    File file = new File(FILE_NAME);
    if (!file.exists()) {
        return;
    }
    customers.clear();
    try (BufferedReader in = new BufferedReader(new FileReader(file))) {
        String line;
        while ((line = in.readLine()) != null) {
            String[] p = line.split("\\|");
            if (p.length == 4) {
                customers.add(new Customer(p[0], p[1], p[2], p[3]));
            }
        }
    } catch (IOException e) {
        System.out.println("Could not load customers: " + e.getMessage());
    }
}}









