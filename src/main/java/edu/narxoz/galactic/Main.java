package edu.narxoz.galactic;

import edu.narxoz.galactic.bodies.Planet;
import edu.narxoz.galactic.bodies.SpaceStation;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.dispatcher.Dispatcher;
import edu.narxoz.galactic.dispatcher.Result;
import edu.narxoz.galactic.drones.*;
import edu.narxoz.galactic.task.DeliveryTask;

public class Main {
    public static void main(String[] args) {
        // 1. Создаем небесные тела
        Planet earth = new Planet("Earth", 0, 0, "Nitrogen-Oxygen");
        SpaceStation iss = new SpaceStation("ISS", 0, 400, 5);

        // 2. Создаем грузы
        Cargo heavyCargo = new Cargo(150, "Heavy machinery parts");
        Cargo lightCargo = new Cargo(8, "Medical supplies");

        // 3. Создаем фабрики дронов
        DroneFactory lightDroneFactory = new LightDroneFactory();
        DroneFactory heavyDroneFactory = new HeavyDroneFactory();

        // 4. Создаем дроны через фабрики
        Drone lightDrone = lightDroneFactory.createDrone("LD-001", 10);
        Drone heavyDrone = heavyDroneFactory.createDrone("HD-001", 200);

        // 5. Создаем задачу
        DeliveryTask heavyTask = new DeliveryTask(earth, iss, heavyCargo);
        DeliveryTask lightTask = new DeliveryTask(earth, iss, lightCargo);

        // 6. Создаем диспетчера
        Dispatcher dispatcher = new Dispatcher();

        // ========== ДЕМОНСТРАЦИЯ ==========

        System.out.println("=== Galactic Delivery Drones Demo (with Factory Pattern) ===\n");

        // Демонстрация работы фабрик
        System.out.println("0. Создание дронов через фабрики:");
        System.out.println("   LightDrone создан: " + lightDrone.getId() +
                " (скорость: " + lightDrone.speedKmPerMin() + " km/min)");
        System.out.println("   HeavyDrone создан: " + heavyDrone.getId() +
                " (скорость: " + heavyDrone.speedKmPerMin() + " km/min)");

        // 1. Неудачное назначение (тяжелый груз для легкого дрона)
        System.out.println("\n1. Попытка назначить тяжелый груз на LightDrone:");
        Result result1 = dispatcher.assignTask(heavyTask, lightDrone);
        System.out.println("   Результат: " + (result1.ok() ? "УСПЕХ" : "НЕУДАЧА"));
        System.out.println("   Причина: " + result1.reason());

        // 2. Успешное назначение
        System.out.println("\n2. Назначение тяжелого груза на HeavyDrone:");
        Result result2 = dispatcher.assignTask(heavyTask, heavyDrone);
        System.out.println("   Результат: " + (result2.ok() ? "УСПЕХ" : "НЕУДАЧА"));
        System.out.println("   Причина: " + result2.reason());

        // 3. Расчет времени
        System.out.println("\n3. Расчет времени доставки:");
        try {
            double time = heavyTask.estimateTime();
            System.out.println("   Оценка времени: " + String.format("%.2f", time) + " минут");
            System.out.println("   Расстояние: " + earth.distanceTo(iss) + " km");
            System.out.println("   Скорость дрона: " + heavyDrone.speedKmPerMin() + " km/min");
        } catch (Exception e) {
            System.out.println("   Ошибка: " + e.getMessage());
        }

        // 4. Завершение задачи
        System.out.println("\n4. Завершение задачи:");
        Result result3 = dispatcher.completeTask(heavyTask);
        System.out.println("   Результат: " + (result3.ok() ? "УСПЕХ" : "НЕУДАЧА"));
        System.out.println("   Причина: " + result3.reason());

        // 5. Финальные статусы
        System.out.println("\n5. Финальные статусы:");
        System.out.println("   Статус HeavyDrone: " + heavyDrone.getStatus());
        System.out.println("   Статус LightDrone: " + lightDrone.getStatus());
        System.out.println("   Состояние задачи: " + heavyTask.getState());

        // Дополнительно: демонстрация создания дронов через фабрику с разными параметрами
        System.out.println("\n6. Дополнительные дроны через фабрику:");
        Drone extraLightDrone = lightDroneFactory.createDrone("LD-002", 15);
        Drone extraHeavyDrone = heavyDroneFactory.createDrone("HD-002", 300);
        System.out.println("   Extra LightDrone: " + extraLightDrone.getId() +
                ", макс. груз: " + extraLightDrone.getMaxPayloadKg() + "kg");
        System.out.println("   Extra HeavyDrone: " + extraHeavyDrone.getId() +
                ", макс. груз: " + extraHeavyDrone.getMaxPayloadKg() + "kg");

        System.out.println("\n=== Демонстрация завершена ===");
    }
}