package model;

public class ChargingSession {
    private String sessionID;
    private double energyConsumed;
    private double totalCost;
    private double rate;   // rate per kwh
    private String status;
    private String portID;

    public ChargingSession(String sessionID,String portID, double rate){

        this.sessionID = sessionID;
        this.portID = portID;
        this.rate = rate;
        this.energyConsumed= 0;
        this.totalCost=0;
        this.status = "ACTIVE";
    }

    public void calculateCost(){
        totalCost = energyConsumed * rate ;
    }

    public void setEnergyConsumed(double energyConsumed){
        if (status.equals("ACTIVE")&& energyConsumed>=0) {
            this.energyConsumed = energyConsumed;
        }
    }

    public void endSession(){
        calculateCost();
        status = "COMPLETED";

    }
    public String getSessionID(){
        return sessionID;
    }

    public double getEnergyConsumed(){
        return energyConsumed;

    }
    public String getPortID() {
        return portID;
    }

    public double getTotalCost(){
        return totalCost;
    }

    public double getRate(){
        return rate;
    }

    public String getStatus(){
        return status;
    }

    public void displaySession() {

        System.out.println("Session ID:" + sessionID);
        System.out.println("Energy consumed: " + energyConsumed + " KWh");
        System.out.println("Rate: Rs. " + rate + " per KWh");
        System.out.println("Total cost: Rs. " + totalCost);
        System.out.println("Status:" + status);

    }


}
