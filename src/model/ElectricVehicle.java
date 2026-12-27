package model;

public class ElectricVehicle {

    private int vehicleId;
    private String model;
    private String registrationNumber;
    private double batteryCapacity;
    private int ownerId;

    public ElectricVehicle(int vehicleId, String model,String registrationNumber, double batteryCapacity,int ownerId) {
        this.vehicleId = vehicleId;
        this.model = model;
        this.registrationNumber = registrationNumber;
        this.batteryCapacity = batteryCapacity;
        this.ownerId = ownerId;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public void setBatteryCapacity(double batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public void displayVehicle() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Model: " + model);
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
        System.out.println("Owner ID: " + ownerId);
        System.out.println("----------------------");
    }
}
