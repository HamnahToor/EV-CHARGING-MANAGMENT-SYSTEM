
package model;

public class ChargingSession {

    private String sessionID;
    private double energyConsumed;
    private double totalCost;
    private double rate;
    private String status;
    private String portID;

    private double batteryCapacity;
    private double startingPercentage;

    // Original constructor for compatibility with existing FileHandler
    public ChargingSession(String sessionID, String portID, double rate) {
        this(sessionID, portID, rate, 0, 0);
    }

    // Constructor with battery information
    public ChargingSession(String sessionID, String portID, double rate,
                           double batteryCapacity, double startingPercentage) {

        if (sessionID == null || sessionID.trim().isEmpty()) {
            throw new IllegalArgumentException("Session ID is invalid.");
        }

        if (portID == null || portID.trim().isEmpty()) {
            throw new IllegalArgumentException("Port ID is invalid.");
        }

        if (rate <= 0 || Double.isNaN(rate) || Double.isInfinite(rate)) {
            throw new IllegalArgumentException("Rate must be greater than zero.");
        }

        if (batteryCapacity < 0 || Double.isNaN(batteryCapacity)
                || Double.isInfinite(batteryCapacity)) {
            throw new IllegalArgumentException("Battery capacity is invalid.");
        }

        if (startingPercentage < 0 || startingPercentage > 100
                || Double.isNaN(startingPercentage)
                || Double.isInfinite(startingPercentage)) {
            throw new IllegalArgumentException("Starting percentage is invalid.");
        }

        this.sessionID = sessionID;
        this.portID = portID;
        this.rate = rate;
        this.batteryCapacity = batteryCapacity;
        this.startingPercentage = startingPercentage;

        this.energyConsumed = 0;
        this.totalCost = 0;
        this.status = "ACTIVE";
    }

    public void calculateCost() {
        totalCost = energyConsumed * rate;
    }

    public void setEnergyConsumed(double energyConsumed) {

        if (!status.equals("ACTIVE")) {
            throw new IllegalStateException("Session is not active.");
        }

        if (energyConsumed < 0 || Double.isNaN(energyConsumed)
                || Double.isInfinite(energyConsumed)) {
            throw new IllegalArgumentException("Invalid energy consumed.");
        }

        this.energyConsumed = energyConsumed;
    }

    // Calculate energy using the final battery percentage
    public void endSession(double finalPercentage) {

        if (!status.equals("ACTIVE")) {
            throw new IllegalStateException("Session is already completed.");
        }

        if (batteryCapacity <= 0) {
            throw new IllegalStateException("Battery capacity is not available.");
        }

        if (Double.isNaN(finalPercentage) || Double.isInfinite(finalPercentage)
                || finalPercentage < startingPercentage || finalPercentage > 100) {
            throw new IllegalArgumentException("Invalid final battery percentage.");
        }

        energyConsumed = batteryCapacity *
                (finalPercentage - startingPercentage) / 100;

        endSession();
    }

    // Complete session after energy has been calculated or loaded
    public void endSession() {

        if (!status.equals("ACTIVE")) {
            throw new IllegalStateException("Session is already completed.");
        }

        calculateCost();
        status = "COMPLETED";
    }

    public String getSessionID() {
        return sessionID;
    }

    public double getEnergyConsumed() {
        return energyConsumed;
    }

    public String getPortID() {
        return portID;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public double getRate() {
        return rate;
    }

    public String getStatus() {
        return status;
    }

    public double getBatteryCapacity() {
        return batteryCapacity;
    }

    public double getStartingPercentage() {
        return startingPercentage;
    }

    public void displaySession() {
        System.out.println("Session ID: " + sessionID);
        System.out.println("Port ID: " + portID);
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
        System.out.println("Starting Battery: " + startingPercentage + "%");
        System.out.println("Energy consumed: " + energyConsumed + " kWh");
        System.out.println("Rate: Rs. " + rate + " per kWh");
        System.out.println("Total cost: Rs. " + totalCost);
        System.out.println("Status: " + status);
    }
}
