import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

public class Main {
    public static void main(String[] args){
        BlockingQueue<Order> orderQueue = new LinkedBlockingQueue<>();
        OrderGenerator generator = new OrderGenerator(orderQueue);
        Thread generatorThread = new Thread(generator);
        generatorThread.start();
        ExecutorService chefs = Executors.newFixedThreadPool(3);
        for (int i = 0; i < 3; i++) {
            chefs.submit(new ChefWorker(orderQueue));
        }
    }
}