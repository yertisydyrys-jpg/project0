package edu.narxoz.galactic.drones;

public class HeavyDrone extends Drone {
    public HeavyDrone(String id, double maxPayloadKg) {
        super(id, maxPayloadKg);
        if (maxPayloadKg <= 0) {
            throw new IllegalArgumentException("maxPayloadKg must be positive");
        }
    }

    @Override
    public double speedKmPerMin() {
        return 5.0; // как в рекомендации
    }
}