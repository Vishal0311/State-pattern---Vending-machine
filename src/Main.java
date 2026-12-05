public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("P1","Pepsi",100,5);
        Product p2 = new Product("P2","Cola",100,1);
        Product p3 = new Product("P3","Mirinda",100,6);
        Product p4 = new Product("P4","Milk",35,7);
        Product p5 = new Product("P5","Curd",20,15);

        VendingMachine vendingMachine = new VendingMachine();
        vendingMachine.addProduct(p1);
        vendingMachine.addProduct(p2);
        vendingMachine.addProduct(p3);
        vendingMachine.addProduct(p4);
        vendingMachine.addProduct(p5);
        vendingMachine.insertMoney(40);
        vendingMachine.selectProduct("P4");
        vendingMachine.dispense();

    }
}