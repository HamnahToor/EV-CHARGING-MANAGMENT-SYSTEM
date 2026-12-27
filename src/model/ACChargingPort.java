package model;

public class ACChargingPort extends ChargingPort {

    public ACChargingPort(String PortID, double PowerRating) {

        super(PortID, PowerRating, "AC");
    }
}