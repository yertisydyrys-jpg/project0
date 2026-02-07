package edu.narxoz.galactic.drones;

public class UniversalDroneFactory {
    public static Drone createDrone(DroneType type, String id, double maxPayloadKg) {
        switch (type) {
            case LIGHT:
                return new LightDrone(id, maxPayloadKg);
            case HEAVY:
                return new HeavyDrone(id, maxPayloadKg);
            default:
                throw new IllegalArgumentException("Unknown drone type: " + type);
        }
    }
}