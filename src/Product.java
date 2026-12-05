import java.util.UUID;

public class Product {

    private String name;
    private double cost;
    private int quantity;
    private final String id;
    public Product(String id, String name, double cost, int quantity) {
        this.name = name;
        this.cost = cost;
        this.quantity = quantity;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }



    @Override
    public String toString() {
        return "Product info: " +
                "name='" + name + '\'' +
                ", cost='" + cost + '\'' +
                ", quantity='" + quantity;
    }

    public String getId() {
        return id;
    }
}
