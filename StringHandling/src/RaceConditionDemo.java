import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class RaceConditionDemo {
    private static int unsafeCounter = 0;
    private static AtomicInteger safeCounter = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        try (ExecutorService exec = Executors.newFixedThreadPool(10)) {
            for (int i = 0; i < 10_000; i++) {
                exec.submit(() -> {
                    unsafeCounter++;
                    safeCounter.incrementAndGet();
                });
            }
        }
        System.out.println("Unsafe counter: " + unsafeCounter);
        System.out.println("Safe counter: " + safeCounter.get());
    }

}
