import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class VendingMachine {

    private final IdleState idleState;
    private final HasMoneyState hasMoneyState;
    private final MaintenanceState maintenanceState;
    private final DispenseState dispenseState;
    private final OutOfStockState outOfStockState;
    private VendingMachineState currentState;

    private final HashMap<String,Product> productMap;
    private double insertedAmount;

    private Product product;

    public VendingMachine() {
        this.productMap = new HashMap<>();
        this.idleState = new IdleState(this);
        this.hasMoneyState = new HasMoneyState(this,productMap);
        this.maintenanceState = new MaintenanceState(this);
        this.dispenseState = new DispenseState(this,productMap);
        this.outOfStockState = new OutOfStockState(this);
        this.currentState = idleState;

    }

    public Product getProduct(){
        return product;
    }

    public double getInsertedAmount(){
        return insertedAmount;
    }

    public VendingMachineState getIdleState(){
        return idleState;
    }
    public VendingMachineState getHasMoneyState(){
        return hasMoneyState;
    }
    public VendingMachineState getMaintenanceState(){
        return maintenanceState;
    }
    public VendingMachineState getOutOfStockState(){
        return outOfStockState;
    }
    public VendingMachineState getDispenseState(){
        return dispenseState;
    }

    public void addProduct(Product product){
        this.productMap.put(product.getId(),product);
    }
    public void changeState(VendingMachineState vendingMachineState){
        this.currentState = vendingMachineState;
    }

    public void insertMoney(double amt){
        currentState.insertMoney(amt);
    }

    public void addInsertedAmount(double amt){
        insertedAmount += amt;
    }

    public void selectProduct(String productId){
        product = productMap.get(productId);
        currentState.selectProduct(productId);
    }

    public void dispense(){

        currentState.dispense(product.getId());
    }

    public void resetInsertedAmt(){
        insertedAmount = 0;
    }

    public void refund(){
        currentState.refund();
    }


}
