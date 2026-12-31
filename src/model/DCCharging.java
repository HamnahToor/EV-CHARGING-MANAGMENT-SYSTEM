
package model;

public class DCCharging extends ChargingPort {

    public DCCharging(String PortID, double PowerRating) {
        super(PortID, PowerRating, "DC");
    }

    @Override
    public double getRatePerKWh() {
        return 60.0;
    }
}
