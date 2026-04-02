package engine;

public class TrafficLight {
    private volatile boolean isGreen = false;

    public boolean isGreen() {
        return isGreen;
    }

    public void startAutoToggle() {
        Thread lightThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(3000);
                    isGreen = !isGreen;
                    System.out.println("\n🚦 ĐÈN GIAO THÔNG CHUYỂN SANG: " + (isGreen ? "🟢 XANH" : "🔴 ĐỎ") + " 🚦\n");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
        lightThread.setDaemon(true);
        lightThread.start();
    }
}