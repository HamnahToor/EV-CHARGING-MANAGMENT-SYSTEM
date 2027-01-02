
package service;

import model.Customer;
import model.ElectricVehicle;
import model.ChargingStation;
import model.ChargingPort;
import model.ChargingSession;
import model.Payment;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

public class FileHandler {

    private static final String SESSION_FILE = "data/sessions.txt";
    private static final String PAYMENT_FILE = "data/payments.txt";

    // SAVE ALL DATA

    public static void saveAll(ChargingManager manager) {

        Customer.saveToFile();
        ElectricVehicle.saveToFile();

        saveSessions(manager);
        savePayments(manager);

        System.out.println("All data saved successfully!");
    }

    // LOAD ALL DATA

    public static void loadAll(ChargingManager manager, ChargingStation station) {

        // Customers must load before vehicles
        Customer.loadFromFile();
        ElectricVehicle.loadFromFile();

        loadSessions(manager, station);
        loadPayments(manager);

        System.out.println("All data loaded successfully!");
    }

    // SAVE SESSIONS

    private static void saveSessions(ChargingManager manager) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SESSION_FILE))) {

            for (int i = 0; i < manager.getSessions().size(); i++) {

                ChargingSession session = manager.getSessions().get(i);

                writer.write(
                        session.getSessionID() + "|" +
                                session.getPortID() + "|" +
                                session.getRate() + "|" +
                                session.getBatteryCapacity() + "|" +
                                session.getStartingPercentage() + "|" +
                                session.getEnergyConsumed() + "|" +
                                session.getStatus()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving sessions: " + e.getMessage());
        }
    }

    // LOAD SESSIONS

    private static void loadSessions(ChargingManager manager, ChargingStation station) {

        File file = new File(SESSION_FILE);

        if (!file.exists()) {
            return;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|");

                String sessionID;
                String portID;
                double rate;
                double batteryCapacity;
                double startingPercentage;
                double energy;
                String status;

                // New format: 7 fields
                if (data.length == 7) {

                    sessionID = data[0];
                    portID = data[1];
                    rate = Double.parseDouble(data[2]);
                    batteryCapacity = Double.parseDouble(data[3]);
                    startingPercentage = Double.parseDouble(data[4]);
                    energy = Double.parseDouble(data[5]);
                    status = data[6];

                }
                // Old format: 5 fields (backward compatibility)
                else if (data.length == 5) {

                    sessionID = data[0];
                    portID = data[1];
                    rate = Double.parseDouble(data[2]);
                    batteryCapacity = 0;
                    startingPercentage = 0;
                    energy = Double.parseDouble(data[3]);
                    status = data[4];

                } else {
                    continue;
                }

                ChargingSession session;

                if (data.length == 7) {
                    session = new ChargingSession(
                            sessionID, portID, rate,
                            batteryCapacity, startingPercentage
                    );
                } else {
                    session = new ChargingSession(sessionID, portID, rate);
                }

                session.setEnergyConsumed(energy);

                if (status.equals("COMPLETED")) {
                    session.endSession();
                } else if (!status.equals("ACTIVE")) {
                    continue;
                }

                manager.addSession(session);

                // Restore occupied ports for active sessions
                if (status.equals("ACTIVE")) {

                    ChargingPort port = station.GetPortByID(portID);

                    if (port != null && port.IsAvailable()) {
                        port.StartCharging();
                    }
                }
            }

            reader.close();

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading sessions: " + e.getMessage());
        }
    }

    // SAVE PAYMENTS

    private static void savePayments(ChargingManager manager) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PAYMENT_FILE))) {

            for (int i = 0; i < manager.getPayments().size(); i++) {

                Payment payment = manager.getPayments().get(i);

                writer.write(
                        payment.getPaymentID() + "|" +
                                payment.getSession().getSessionID() + "|" +
                                payment.getPaymentMethod() + "|" +
                                payment.getPaymentStatus()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving payments: " + e.getMessage());
        }
    }

    // LOAD PAYMENTS

    private static void loadPayments(ChargingManager manager) {

        File file = new File(PAYMENT_FILE);

        if (!file.exists()) {
            return;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|");

                if (data.length != 4) {
                    continue;
                }

                String paymentID = data[0];
                String sessionID = data[1];
                String method = data[2];
                String status = data[3];

                ChargingSession session = manager.getSessionByID(sessionID);

                if (session == null || !session.getStatus().equals("COMPLETED")) {
                    continue;
                }

                Payment payment = new Payment(paymentID, session, method);

                if (status.equals("PAID")) {
                    payment.processPayment();
                }

                manager.addPayment(payment);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error loading payments: " + e.getMessage());
        }
    }
}
