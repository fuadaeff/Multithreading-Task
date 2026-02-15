import java.util.Random;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;

public class OrderGenerator implements Runnable{
    private BlockingQueue<Order> queue;
    private int orderId = 1;
    private String[] foods = {"Burger","Pizza","Shawarma","Lahmacun","Doner"};
    private Random random = new Random();

    OrderGenerator(BlockingQueue<Order> queue) {
        this.queue = queue;
    }

    public void run() {
        try {
            while (true) {
                String food = foods[random.nextInt(foods.length)];
                Order order = new Order(orderId++, food);
                queue.put(order);
                System.out.println("New order: " + food);
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
