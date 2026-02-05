package edu.narxoz.galactic.drones;

public class LightDrone extends Drone {
    public LightDrone(String id, double maxPayloadKg) {
        super(id, maxPayloadKg);
        if (maxPayloadKg <= 0) {
            throw new IllegalArgumentException("maxPayloadKg must be positive");
        }
    }

    @Override
    public double speedKmPerMin() {
        return 10.0; // как в рекомендации
    }
}