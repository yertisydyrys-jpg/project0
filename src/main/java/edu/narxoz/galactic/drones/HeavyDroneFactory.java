package edu.narxoz.galactic.drones;

public class HeavyDroneFactory implements DroneFactory {
    @Override
    public Drone createDrone(String id, double maxPayloadKg) {
        return new HeavyDrone(id, maxPayloadKg);
    }
}