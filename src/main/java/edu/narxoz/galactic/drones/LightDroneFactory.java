package edu.narxoz.galactic.drones;

public class LightDroneFactory implements DroneFactory {
    @Override
    public Drone createDrone(String id, double maxPayloadKg) {
        return new LightDrone(id, maxPayloadKg);
    }
}