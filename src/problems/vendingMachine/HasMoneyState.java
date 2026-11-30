package problems.vendingMachine;

public class HasMoneyState implements VendingState {
    @Override
    public void insertMoney(VendingMachine vendingMachine, double amount) {
        vendingMachine.setCurrentBalance(vendingMachine.getCurrentBalance() + amount);
        System.out.println("Inserted money: " + amount);
    }
    
    @Override
    public void selectProduct(VendingMachine vendingMachine, String productCode) {
        System.out.println("Product selected: " + productCode);
        vendingMachine.dispenseProduct(productCode);
    }

    @Override
    public void dispenseProduct(VendingMachine vendingMachine, String productCode) {
        Product product = vendingMachine.getProduct(productCode);
        if(product.getPrice() > vendingMachine.getCurrentBalance()) {
            System.out.println("Insufficient balance. Please insert more money.");
            return;
        }
        if(product.getQuantity() <= 0) {
            System.out.println("Product out of stock.");
            return;
        }
        product.setQuantity(product.getQuantity() - 1);
        System.out.println("Dispensing product: " + productCode);
        vendingMachine.setCurrentBalance(vendingMachine.getCurrentBalance() - product.getPrice()); // Reset balance after dispensing
    }

    @Override
    public void cancelTransaction(VendingMachine vendingMachine) {
        System.out.println("Transaction cancelled. Returning money: " + vendingMachine.getCurrentBalance());
        vendingMachine.setCurrentBalance(0.0); // Reset balance on cancellation
        vendingMachine.setState(new IdleState());
    }   
}
