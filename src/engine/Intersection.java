package engine;

import entity.Vehicle;
import exception.CollisionException;
import exception.TrafficJamException;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Intersection {
    private static final int MAX_CAPACITY = 10;
    private final BlockingQueue<Vehicle> waitingQueue;
    private final Lock lock;
    private final Condition canCross;
    private boolean isOccupied;

    public Intersection() {
        this.waitingQueue = new ArrayBlockingQueue<>(MAX_CAPACITY);
        this.lock = new ReentrantLock(true);
        this.canCross = lock.newCondition();
        this.isOccupied = false;
    }

    public void arrive(Vehicle vehicle) throws TrafficJamException {
        if (!waitingQueue.offer(vehicle)) {
            throw new TrafficJamException("💥 KẸT XE: " + vehicle.getId() + " không thể vào ngã tư do hàng chờ đã đầy!");
        }
        System.out.println("⬇️ " + vehicle.getId() + " đã vào hàng chờ. (Số xe đang chờ: " + waitingQueue.size() + ")");
    }

    public void cross(Vehicle vehicle, TrafficLight light) {
        lock.lock();
        try {
            while (isOccupied || (!light.isGreen() && !vehicle.isPriority())) {
                if (!light.isGreen() && !vehicle.isPriority()) {
                    System.out.println("   🛑 " + vehicle.getId() + " đang dừng chờ đèn đỏ...");
                } else if (isOccupied) {
                    System.out.println("   ⚠️ " + vehicle.getId() + " đang đợi vì ngã tư ĐANG CÓ XE CHẠY QUA...");
                }
                canCross.await();
            }

            if (isOccupied) {
                throw new CollisionException("🔥 TAI NẠN TRỰC DIỆN: " + vehicle.getId() + " đâm vào xe khác giữa ngã tư!");
            }

            isOccupied = true;
            waitingQueue.remove(vehicle);

            if (vehicle.isPriority()) {
                System.out.println("🚑 [ƯU TIÊN] " + vehicle.getId() + " ĐANG VƯỢT QUA NGÃ TƯ (Bỏ qua đèn đỏ)!");
            } else {
                System.out.println("🚙 " + vehicle.getId() + " đang di chuyển qua ngã tư...");
            }

            Thread.sleep(1000);

            System.out.println("✅ " + vehicle.getId() + " ĐÃ QUA NGÃ TƯ THÀNH CÔNG.");

            isOccupied = false;
            canCross.signalAll();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }
}