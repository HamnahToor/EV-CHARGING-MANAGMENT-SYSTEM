
package model;

public class ACChargingPort extends ChargingPort {

    public ACChargingPort(String PortID, double PowerRating) {
        super(PortID, PowerRating, "AC");
    }

    @Override
    public double getRatePerKWh() {
        return 40.0;
    }
}
