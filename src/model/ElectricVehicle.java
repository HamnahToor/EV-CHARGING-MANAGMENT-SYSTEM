package model;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class ElectricVehicle {

    private String vehicleId;
    private String model;
    private String registrationNumber;
    private double batteryCapacity;
    private Customer owner;

    public ElectricVehicle() {

    }
    public ElectricVehicle(String vehicleId, String model, String registrationNumber,
        double batteryCapacity, Customer owner){
            this.vehicleId = vehicleId;
            this.model = model;
            this.registrationNumber = registrationNumber;
            this.batteryCapacity = batteryCapacity;
            this.owner = owner;
        }
    }
















