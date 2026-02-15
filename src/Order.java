import java.util.UUID;

public class Order {
    private int id;
    private String description;

    Order(int id,String description) {
        this.id = id;
        this.description = description;
    }

    public void proccess(){
        Thread thread = new Thread();
        try {
            thread.sleep(1000);
            System.out.println("Order: " + id + ", " + description + " is ready.");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }
}
