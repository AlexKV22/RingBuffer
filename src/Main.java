import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        RingBuffer<Integer> ringBuffer = new RingBuffer<>(5);
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        for (int i = 0; i < 5; i++) {
            executorService.submit(() -> {
                ringBuffer.add(1);
                ringBuffer.add(2);
                ringBuffer.add(500, 4);
                System.out.println(ringBuffer);
            });
        }
        executorService.shutdown();
    }
}