import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;

public class ChefWorker implements Runnable{
    private BlockingQueue<Order> queue;
    public ChefWorker(BlockingQueue<Order> queue) {
        this.queue =queue;

    }
    public void run() {
        try {
            while (true) {
                Order order = queue.take();
                order.proccess();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
