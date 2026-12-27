package model;

public class Customer {

    private String CustomerId;
    private String name;
    private String email;
    private String phoneNumber;


    public Customer(String CustomerId, String name, String email, String phoneNumber) {
        this.CustomerId = CustomerId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getCustomerId() {
        return CustomerId;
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
        this.CustomerId = customerId;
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
    System.out.println("ID: " + CustomerId + " | Name: " + name
            + " | Email: " + email + " | Phone: " + phoneNumber);
}}
private static final ArrayList<Customer> customers = new ArrayList<>();

private static boolean isValid(String value) {
    return value != null && !value.trim().isEmpty() && !value.contains("|");
}

public static Customer findById(String id) {
    for (Customer c : customers) {
        if (c.CustomerId.equalsIgnoreCase(id)) {
            return c;
        }
    }
    return null;
}













