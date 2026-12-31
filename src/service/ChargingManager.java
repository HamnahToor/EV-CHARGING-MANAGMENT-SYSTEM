package service;
import model.ChargingPort;
import model.ChargingStation;

import model.ChargingSession;
import model.Payment;

import java.util.ArrayList;

public class ChargingManager {

    private ChargingStation station;
    private ArrayList<ChargingSession> sessions;
    private ArrayList<Payment> payments;

    public ChargingManager(ChargingStation station){
        if (station == null) {
            throw new IllegalArgumentException("Charging station cannot be null.");
        }

        sessions = new ArrayList<>();
        payments = new ArrayList<>();
        this.station = station;
    }

    public void addSession(ChargingSession session) {

        if (session == null) {
            throw new IllegalArgumentException("Session cannot be null.");
        }

        if (getSessionByID(session.getSessionID()) != null) {
            throw new IllegalArgumentException("Session already exists.");
        }

        sessions.add(session);
    }

    public void addPayment(Payment payment) {

        if (payment == null) {
            throw new IllegalArgumentException("Payment cannot be null.");
        }

        if (getPaymentByID(payment.getPaymentID()) != null) {
            throw new IllegalArgumentException("Payment already exists.");
        }

        payments.add(payment);
    }
    public ArrayList<Payment> getPayments(){

        return payments;
    }

    public ArrayList<ChargingSession> getSessions() {
        return sessions;
    }

    public ChargingSession getSessionByID(String sessionID) {
         if (sessionID == null){
             return null;
         }
        for(int i = 0; i< sessions.size(); i++){
            if (sessions.get(i).getSessionID().equalsIgnoreCase(sessionID)) {
                return sessions.get(i);
            }
        }

        return null;
    }


    public void startSession(String sessionID, String portID,
                             double batteryCapacity, double startingPercentage) {

        if (sessionID == null || sessionID.trim().isEmpty()) {
            throw new IllegalArgumentException("Session ID cannot be empty.");
        }

        if (portID == null || portID.trim().isEmpty()) {
            throw new IllegalArgumentException("Port ID cannot be empty.");
        }

        if (getSessionByID(sessionID) != null) {
            throw new IllegalArgumentException("Session ID already exists.");
        }

        if (batteryCapacity <= 0 || Double.isNaN(batteryCapacity)
                || Double.isInfinite(batteryCapacity)) {
            throw new IllegalArgumentException("Invalid battery capacity.");
        }

        if (startingPercentage < 0 || startingPercentage >= 100
                || Double.isNaN(startingPercentage)
                || Double.isInfinite(startingPercentage)) {
            throw new IllegalArgumentException("Invalid starting battery percentage.");
        }

        ChargingPort port = station.GetPortByID(portID);

        if (port == null) {
            throw new IllegalArgumentException("Invalid port ID.");
        }

        if (!port.IsAvailable()) {
            throw new IllegalStateException("This port is already occupied.");
        }

        // Get charging rate using polymorphism
        double rate = port.getRatePerKWh();

        ChargingSession session = new ChargingSession(
                sessionID,
                portID,
                rate,
                batteryCapacity,
                startingPercentage
        );

        port.StartCharging();
        sessions.add(session);

        System.out.println("Charging session started successfully!");
        System.out.println("Session ID: " + sessionID);
        System.out.println("Port ID: " + portID);
        System.out.println("Charging rate: Rs. " + rate + " per kWh");
    }



    public void endSession(String sessionID, double finalPercentage) {

        if (sessionID == null || sessionID.trim().isEmpty()) {
            throw new IllegalArgumentException("Session ID cannot be empty.");
        }

        ChargingSession session = getSessionByID(sessionID);

        if (session == null) {
            throw new IllegalArgumentException("Session not found.");
        }

        if (!session.getStatus().equals("ACTIVE")) {
            throw new IllegalStateException("This session is already completed.");
        }

        ChargingPort port = station.GetPortByID(session.getPortID());

        if (port == null) {
            throw new IllegalStateException("Charging port not found.");
        }

        // Calculate energy and cost using final battery percentage
        session.endSession(finalPercentage);

        // Release the charging port
        port.StopCharging();

        System.out.println("\nCharging session completed successfully!");
        System.out.println("Session ID: " + session.getSessionID());
        System.out.println("Energy Consumed: " + session.getEnergyConsumed() + " KWH");
        System.out.println("Total Cost: Rs. " + session.getTotalCost());
    }

     public void createPayment(String paymentID, String sessionID, String paymentMethod){
        ChargingSession session = getSessionByID(sessionID);
        if(session==null){
            throw new IllegalArgumentException("Session not found.");



        }

         if(!session.getStatus().equals("COMPLETED")){
             throw new IllegalArgumentException("Session is not completed yet.");
         }
         if (paymentID == null || paymentID.isEmpty()) {
             throw new IllegalArgumentException("Payment ID cannot be empty.");
         }

         for (int i = 0; i < payments.size(); i++) {

             if (payments.get(i).getPaymentID().equalsIgnoreCase(paymentID)) {
                 throw new IllegalArgumentException("Payment ID already exists.");
             }

         }
         if (paymentMethod == null || paymentMethod.isEmpty()) {
             throw new IllegalArgumentException("Payment method cannot be empty.");
         }

         if (!paymentMethod.equalsIgnoreCase("CASH") &&
                 !paymentMethod.equalsIgnoreCase("CARD")) {
             throw new IllegalArgumentException("Invalid payment method. Use CASH or CARD.");
         }
         for (int i = 0; i < payments.size(); i++) {

             if (payments.get(i).getSession().getSessionID().equalsIgnoreCase(sessionID)) {
                 throw new IllegalArgumentException("Payment already exists for this session.");
             }

         }
         Payment payment = new Payment(paymentID, session, paymentMethod);
          payments.add(payment);
          payment.processPayment();
         System.out.println("payment processed successfully!");


     }
    public void displayAllSessions() {

        if (sessions.isEmpty()) {
            System.out.println("No charging sessions found.");
            return;
        }

        for (int i = 0; i < sessions.size(); i++) {

            System.out.println("\n----------------------------");
            sessions.get(i).displaySession();

        }

    }

    public Payment getPaymentByID(String paymentID) {

        if (paymentID == null) {
            return null;
        }

        for (int i = 0; i < payments.size(); i++) {

            if (payments.get(i).getPaymentID().equalsIgnoreCase(paymentID)) {
                return payments.get(i);
            }

        }

        return null;
    }

    public void displayAllPayments() {

        if (payments.isEmpty()) {
            System.out.println("No payments found.");
            return;
        }

        for (int i = 0; i < payments.size(); i++) {

            System.out.println("\n----------------------------");
            payments.get(i).displayPayment();

        }

    }



}
