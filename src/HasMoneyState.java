import java.util.HashMap;
import java.util.List;

public class HasMoneyState implements VendingMachineState{

    private VendingMachine vendingMachine;
    private final HashMap<String,Product> product;
    public HasMoneyState(VendingMachine vendingMachine, HashMap<String, Product> product) {
        this.vendingMachine = vendingMachine;
        this.product = product;
    }

    @Override
    public void insertMoney(double amount) {
        System.out.println("Money already been inserted.");
    }

    @Override
    public void selectProduct(String productId) {
        Product pd = product.get(productId);
        if(pd==null){
            System.out.println("Product not available or Invalid product");
            return;
        }
        if(pd.getQuantity() == 0){
            System.out.println(pd.getName()+" currently not available");
            vendingMachine.changeState(vendingMachine.getOutOfStockState());
            return;
        }
        if(pd.getCost() > vendingMachine.getInsertedAmount()){
            System.out.println("Need "+(pd.getCost()- vendingMachine.getInsertedAmount())+" more.");
            return;
        }
        double refundingAmt = (Math.abs(pd.getCost()- vendingMachine.getInsertedAmount()));
        System.out.println("Selected product is: "+pd.toString()+
                ". Refunding amt: "+ refundingAmt);
        vendingMachine.changeState(vendingMachine.getDispenseState());




    }

    @Override
    public void dispense(String productId) {

    }

    @Override
    public void refund() {

    }
}
