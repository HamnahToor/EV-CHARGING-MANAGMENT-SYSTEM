package service;

import model.ChargingSession;
import model.Payment;

import java.util.ArrayList;

public class ChargingManager {


    private ArrayList<ChargingSession> sessions;
    private ArrayList<Payment> payments;

    public ChargingManager(){
        sessions = new ArrayList<>();
        payments = new ArrayList<>();
    }
}
