package problems.vendingMachine;

public class IdleState implements VendingState {
    @Override
    public void insertMoney(VendingMachine vendingMachine, double amount) {
        vendingMachine.setCurrentBalance(vendingMachine.getCurrentBalance() + amount);
        System.out.println("Inserted money: " + amount);
        vendingMachine.setState(new HasMoneyState());
    }

    @Override
    public void selectProduct(VendingMachine vendingMachine, String productCode) {
        System.out.println("Please insert money first.");
    }

    @Override
    public void dispenseProduct(VendingMachine vendingMachine, String productCode) {
        System.out.println("Please insert money and select a product first.");
    }

    @Override
    public void cancelTransaction(VendingMachine vendingMachine) {
        System.out.println("No transaction to cancel.");
    }
    
}
