package problems.vendingMachine;

public class Main {
    public static void main(String[] args) {
        VendingMachine vendingMachine = new VendingMachine();
        vendingMachine.addProduct(new Product("A1", "Coke", 1.5, 10));
        vendingMachine.addProduct(new Product("B2", "Pepsi", 1.0, 5));
        vendingMachine.addProduct(new Product("C3", "Water", 0.5, 20));

        // Simulate user interactions
        vendingMachine.insertMoney(2.0);
        vendingMachine.selectProduct("A1");
        // vendingMachine.dispenseProduct("A1");

        vendingMachine.insertMoney(0.5);
        vendingMachine.selectProduct("B2");
        // vendingMachine.cancelTransaction();
        vendingMachine.selectProduct("C3");
        
    }
    
}
