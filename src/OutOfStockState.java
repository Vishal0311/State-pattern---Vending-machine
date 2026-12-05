public class OutOfStockState implements VendingMachineState{

    private VendingMachine vendingMachine;

    public OutOfStockState(VendingMachine vendingMachine) {
        this.vendingMachine = vendingMachine;
    }

    @Override
    public void insertMoney(double amount) {

    }

    @Override
    public void selectProduct(String product) {

    }

    @Override
    public void dispense(String productId) {

    }

    @Override
    public void refund() {

    }
}
