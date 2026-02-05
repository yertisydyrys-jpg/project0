package edu.narxoz.galactic.dispatcher;

import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.drones.DroneStatus;
import edu.narxoz.galactic.task.DeliveryTask;
import edu.narxoz.galactic.task.TaskState;

public class Dispatcher {
    public Result assignTask(DeliveryTask task, Drone drone) {
        // Проверка на null
        if (task == null || drone == null) {
            return new Result(false, "Task or drone is null");
        }

        // Проверка статуса дрона
        if (drone.getStatus() != DroneStatus.IDLE) {
            return new Result(false, "Drone is not IDLE");
        }

        // Проверка веса груза
        if (task.getCargo().getWeightKg() > drone.getMaxPayloadKg()) {
            return new Result(false, "Cargo weight exceeds drone max payload");
        }

        // Проверка состояния задачи
        if (task.getState() != TaskState.CREATED) {
            return new Result(false, "Task is not in CREATED state");
        }

        // Успешное назначение
        task.setState(TaskState.ASSIGNED);
        task.setAssignedDrone(drone);
        drone.setStatus(DroneStatus.IN_FLIGHT);
        return new Result(true, null);
    }

    public Result completeTask(DeliveryTask task) {
        if (task == null) {
            return new Result(false, "Task is null");
        }

        if (task.getState() != TaskState.ASSIGNED) {
            return new Result(false, "Task is not in ASSIGNED state");
        }

        Drone assignedDrone = task.getAssignedDrone();
        if (assignedDrone == null) {
            return new Result(false, "No drone assigned to task");
        }

        if (assignedDrone.getStatus() != DroneStatus.IN_FLIGHT) {
            return new Result(false, "Assigned drone is not IN_FLIGHT");
        }

        // Успешное завершение
        task.setState(TaskState.DONE);
        assignedDrone.setStatus(DroneStatus.IDLE);
        return new Result(true, null);
    }
}