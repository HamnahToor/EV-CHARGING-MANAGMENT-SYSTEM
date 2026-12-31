
package model;

public abstract class ChargingPort {

    protected String PortID;
    protected double PowerRating;
    protected boolean Available;
    protected String Type;

    public ChargingPort(String portID, double powerRating, String type) {

        if (portID == null || portID.trim().isEmpty()) {
            throw new IllegalArgumentException("Port ID is invalid.");
        }

        if (powerRating <= 0 || Double.isNaN(powerRating)
                || Double.isInfinite(powerRating)) {
            throw new IllegalArgumentException("Power rating must be greater than zero.");
        }

        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Charging type is invalid.");
        }

        this.PortID = portID;
        this.PowerRating = powerRating;
        this.Type = type;
        this.Available = true;
    }

    // Abstract method: child classes must provide their own rate
    public abstract double getRatePerKWh();

    public String GetPortID() {
        return PortID;
    }

    public double GetPowerRating() {
        return PowerRating;
    }

    public String GetType() {
        return Type;
    }

    public boolean IsAvailable() {
        return Available;
    }

    public void SetPortID(String portID) {

        if (portID == null || portID.trim().isEmpty()) {
            throw new IllegalArgumentException("Port ID is invalid.");
        }

        this.PortID = portID;
    }

    public void SetPowerRating(double powerRating) {

        if (powerRating <= 0 || Double.isNaN(powerRating)
                || Double.isInfinite(powerRating)) {
            throw new IllegalArgumentException("Invalid power rating.");
        }

        this.PowerRating = powerRating;
    }

    public void SetAvailable(boolean available) {
        this.Available = available;
    }

    public void StartCharging() {

        if (Available) {
            System.out.println("Charging Started at " + PortID + " port");
            Available = false;
        } else {
            System.out.println(PortID + " port not Available");
        }
    }

    public void StopCharging() {

        if (!Available) {
            System.out.println("Charging Stopped at " + PortID + " port");
            Available = true;
        } else {
            System.out.println(PortID + " port is already available.");
        }
    }

    public double CalculateChargingTime(double PercentageRequired,
                                        double BatteryCapacity,
                                        double CurrentPercentage) {

        if (BatteryCapacity <= 0 || Double.isNaN(BatteryCapacity)
                || Double.isInfinite(BatteryCapacity)) {
            throw new IllegalArgumentException("Invalid battery capacity.");
        }

        if (CurrentPercentage < 0 || CurrentPercentage >= 100
                || Double.isNaN(CurrentPercentage)
                || Double.isInfinite(CurrentPercentage)) {
            throw new IllegalArgumentException("Invalid current percentage.");
        }

        if (PercentageRequired <= CurrentPercentage || PercentageRequired > 100
                || Double.isNaN(PercentageRequired)
                || Double.isInfinite(PercentageRequired)) {
            throw new IllegalArgumentException("Invalid required percentage.");
        }

        double RemainingPercentage = PercentageRequired - CurrentPercentage;

        double RequiredEnergy = BatteryCapacity * RemainingPercentage / 100;

        return (RequiredEnergy / PowerRating) * 60;
    }

    public String ConvertTime(double Time) {

        int TotalMinutes = (int) Time;

        int Hours = TotalMinutes / 60;
        int Minutes = TotalMinutes % 60;

        return Hours + " hours " + Minutes + " mins";
    }

    public void Display(double PercentageRequired, double BatteryCapacity,
                        double CurrentPercentage, double RequiredPercentage) {

        System.out.println("Port ID: " + GetPortID());
        System.out.println("Type: " + GetType());
        System.out.println("Power Rating: " + GetPowerRating() + " kW");
        System.out.println("Rate: Rs. " + getRatePerKWh() + " per kWh");
        System.out.println("Available: " + Available);

        double Time = CalculateChargingTime(
                PercentageRequired, BatteryCapacity, CurrentPercentage);

        System.out.println("Total Charged Percentage: " + RequiredPercentage + "%");
        System.out.println("Charging Time: " + ConvertTime(Time));
    }
}
