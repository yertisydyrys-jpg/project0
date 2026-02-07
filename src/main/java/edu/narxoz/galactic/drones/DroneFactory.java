package edu.narxoz.galactic.drones;

public interface DroneFactory {
    Drone createDrone(String id, double maxPayloadKg);
}