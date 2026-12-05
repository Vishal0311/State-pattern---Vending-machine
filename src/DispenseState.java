import java.util.HashMap;

public class DispenseState implements VendingMachineState{

    private VendingMachine vendingMachine;
    private HashMap<String,Product> productMap;
    public DispenseState(VendingMachine vendingMachine, HashMap<String, Product> productMap) {
        this.vendingMachine = vendingMachine;
        this.productMap = productMap;
    }

    @Override
    public void insertMoney(double amount) {

    }

    @Override
    public void selectProduct(String product) {

    }

    @Override
    public void dispense(String productId) {
        Product product = productMap.get(productId);
        productMap.remove(productId);
        productMap.put(productId,
                new Product(product.getId(),product.getName(),product.getCost(),product.getQuantity()-1));
        vendingMachine.changeState(vendingMachine.getIdleState());
        vendingMachine.resetInsertedAmt();
        System.out.println("Product dispatched");
    }

    @Override
    public void refund() {

    }
}
