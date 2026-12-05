public interface VendingMachineState {
    void insertMoney(double amount);
    void selectProduct(String productId);
    void dispense(String productId);
    void refund();
}
