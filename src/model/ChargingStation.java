package model;

public class ChargingStation {

    private String StationID;
    private String StationName;
    private String Location;

    ChargingPort[] Ports = new ChargingPort[10];

    public ChargingStation() {

        Ports[0] = new ACChargingPort("P1", 7);
        Ports[1] = new DCCharging("P2", 30);
        Ports[2] = new ACChargingPort("P3", 11);
        Ports[3] = new DCCharging("P4", 50);
        Ports[4] = new ACChargingPort("P5", 22);
        Ports[5] = new DCCharging("P6", 60);
        Ports[6] = new ACChargingPort("P7", 11);
        Ports[7] = new DCCharging("P8", 120);
        Ports[8] = new ACChargingPort("P9", 22);
        Ports[9] = new DCCharging("P10", 180);

    }

    public void ShowFastPorts(double PercentageRequired, double BatteryCapacity,double CurrentPercentage) {

        System.out.println("\nFast Charging Ports");

        boolean Found = false;
        for(int i = 0; i < Ports.length; i++) {

            if(Ports[i].GetType().equals("DC") && Ports[i].IsAvailable()) {

                double Time = Ports[i].CalculateChargingTime(PercentageRequired, BatteryCapacity,CurrentPercentage);

                System.out.println("Port ID: " + Ports[i].GetPortID() + " | Type: " + Ports[i].GetType() + " | Power: " + Ports[i].GetPowerRating() + " kW | Time: " +Ports[i].ConvertTime(Time));
                Found = true;
            }
        }
        if(!Found) {
            System.out.println("No Available Fast Charging Ports");
        }
    }

    public void ShowSlowPorts(double PercentageRequired, double BatteryCapacity,double CurrentPercentage) {

        System.out.println("\nSLOW CHARGING PORTS");
        boolean Found = false;
        for(int i = 0; i < Ports.length; i++) {

            if(Ports[i].GetType().equals("AC") && Ports[i].IsAvailable()) {

                double Time = Ports[i].CalculateChargingTime(PercentageRequired, BatteryCapacity,CurrentPercentage);

                System.out.println("Port ID: " + Ports[i].GetPortID() + " | Type: " + Ports[i].GetType() + " | Power: " + Ports[i].GetPowerRating() + " kW | Time: " + Ports[i].ConvertTime(Time));
                Found = true;
            }
        }
        if(!Found) {
            System.out.println(
                    "No Available Slow Charging Ports");
        }
    }

    public ChargingPort GetPortByID(String PortID) {

        for(int i = 0; i < Ports.length; i++) {

            if(Ports[i].GetPortID().equals(PortID)) {

                return Ports[i];
            }
        }

        return null;
    }

    public void UpdatePortAvailability(String PortID, String Status) {

        ChargingPort P = GetPortByID(PortID);

        if(P == null) {

            System.out.println("Invalid Port ID");
            return;
        }

        if(Status.equals("STARTED")) {

            P.SetAvailable(false);
        }

        else if(Status.equals("STOPPED")) {

            P.SetAvailable(true);
        }
    }
}