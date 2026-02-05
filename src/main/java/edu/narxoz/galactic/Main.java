package edu.narxoz.galactic;

import edu.narxoz.galactic.bodies.Planet;
import edu.narxoz.galactic.bodies.SpaceStation;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.dispatcher.Dispatcher;
import edu.narxoz.galactic.dispatcher.Result;
import edu.narxoz.galactic.drones.HeavyDrone;
import edu.narxoz.galactic.drones.LightDrone;
import edu.narxoz.galactic.task.DeliveryTask;

public class Main {
    public static void main(String[] args) {
        // 1. Создаем небесные тела
        Planet earth = new Planet("Earth", 0, 0, "Nitrogen-Oxygen");
        SpaceStation iss = new SpaceStation("ISS", 0, 400, 5);

        // 2. Создаем грузы
        Cargo heavyCargo = new Cargo(150, "Heavy machinery parts");

        // 3. Создаем дроны
        LightDrone lightDrone = new LightDrone("LD-001", 10);
        HeavyDrone heavyDrone = new HeavyDrone("HD-001", 200);

        // 4. Создаем задачу
        DeliveryTask heavyTask = new DeliveryTask(earth, iss, heavyCargo);

        // 5. Создаем диспетчера
        Dispatcher dispatcher = new Dispatcher();

        // ========== ДЕМОНСТРАЦИЯ ==========

        System.out.println("=== Galactic Delivery Drones Demo ===\n");

        // 1. Неудачное назначение (тяжелый груз для легкого дрона)
        System.out.println("1. Попытка назначить тяжелый груз на LightDrone:");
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
        System.out.println("   Состояние задачи: " + heavyTask.getState());

        System.out.println("\n=== Демонстрация завершена ===");
    }
}