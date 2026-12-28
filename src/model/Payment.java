package model;

public class Payment {

    private String paymentID;
    private ChargingSession session;  //association
    private double amount;
    private String paymentMethod;
    private String paymentStatus;

    public Payment(String paymentID, ChargingSession session, String paymentMethod){
        //CHECK IF SESSION WAS ALREADY COMPLETED
        if (session == null || !session.getStatus().equals("COMPLETED")) {
            throw new IllegalArgumentException("Session must be completed before payment");
        }

        this.paymentID = paymentID;
        this.session = session;
        this.amount = session.getTotalCost();
        this.paymentMethod = paymentMethod;
        this.paymentStatus = "PENDING";
    }

    //GETTERS

    public String getPaymentID() {
        return paymentID;
    }


    public ChargingSession getSession() {
        return session;
    }

    public double getAmount() {
        return amount;
    }
    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void processPayment(){
        paymentStatus = "PAID";
    }


    public void displayPayment() {

        System.out.println("Payment ID:" + paymentID);
        System.out.println("Session ID " + session.getSessionID());
        System.out.println("Amount: Rs." + amount);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Payment Status: " + paymentStatus);

    }



}
