public class IdleState implements VendingMachineState{

    private VendingMachine vendingMachine;
    IdleState(VendingMachine vendingMachine){
        this.vendingMachine = vendingMachine;
    }
    @Override
    public void insertMoney(double amount) {
        System.out.println("Amount received: "+amount);
        vendingMachine.addInsertedAmount(amount);
        vendingMachine.changeState(vendingMachine.getHasMoneyState());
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
