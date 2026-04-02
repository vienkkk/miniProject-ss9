package engine;

import entity.PriorityVehicle;
import entity.StandardVehicle;
import entity.Vehicle;
import exception.TrafficJamException;

public class IntersectionDemo {
    public static void main(String[] args) {
        System.out.println("=== BẮT ĐẦU MÔ PHỎNG HỆ THỐNG ĐIỀU PHỐI NGÃ TƯ (NHÓM 3) ===\n");

        Intersection intersection = new Intersection();
        TrafficLight trafficLight = new TrafficLight();

        trafficLight.startAutoToggle();

        for (int i = 1; i <= 12; i++) {
            int carId = i;
            Thread carThread = new Thread(() -> {
                Vehicle car = (carId % 5 == 0) ? new PriorityVehicle("Xe Cứu Thương #" + carId)
                        : new StandardVehicle("Ô tô #" + carId);
                try {
                    intersection.arrive(car);
                    intersection.cross(car, trafficLight);
                } catch (TrafficJamException e) {
                    System.err.println(e.getMessage());
                }
            });

            try {
                Thread.sleep((long) (Math.random() * 300 + 200));
            } catch (InterruptedException ignored) {}

            carThread.start();
        }
    }
}