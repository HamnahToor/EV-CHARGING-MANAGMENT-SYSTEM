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

    public void addSession(ChargingSession session){
        sessions.add(session);
    }

    public void addPayment(Payment payment){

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

    public void startSession(String sessionID, String portID, double rate){

        if (sessionID == null || sessionID.isEmpty()) {
            throw new IllegalArgumentException("Session ID cannot be empty.");
        }

        if (portID == null || portID.isEmpty()) {
            throw new IllegalArgumentException("Port ID cannot be empty.");
        }

        if (getSessionByID(sessionID) != null) {
            throw new IllegalArgumentException("Session ID already exists.");
        }

        if (rate <= 0) {
            throw new IllegalArgumentException("Charging rate must be greater than zero.");
        }

        ChargingPort port = station.GetPortByID(portID);

        if (port == null){
            throw new IllegalArgumentException("Invalid port ID.");

        }

        if (!port.IsAvailable()){
            throw new IllegalStateException("this port is already occupied.");

        }

        ChargingSession session = new ChargingSession(sessionID, portID, rate);

        port.StartCharging();
        sessions.add(session);

        System.out.println("Charging session started successfully!");
    }


    public void endSession(String sessionID, double energyConsumed){

        ChargingSession session = getSessionByID(sessionID);

        if (session == null) {
            throw new IllegalArgumentException("Session not found.");
        }

        if (!session.getStatus().equals("ACTIVE")) {
            throw new IllegalStateException("Session is already completed.");
        }

        if (energyConsumed < 0) {
            throw new IllegalArgumentException("Energy consumed cannot be negative.");
        }

        ChargingPort port = station.GetPortByID(session.getPortID());

        if (port == null) {
            throw new IllegalStateException("Session's charging port was not found.");
        }

        session.setEnergyConsumed(energyConsumed);
        session.endSession();

        port.StopCharging();

        System.out.println("Charging session ended successfully!");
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
