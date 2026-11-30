package problems.vendingMachine;

public interface VendingState {
    void insertMoney(VendingMachine vendingMachine, double amount);
    void selectProduct(VendingMachine vendingMachine, String productCode);
    void dispenseProduct(VendingMachine vendingMachine, String productCode);
    void cancelTransaction(VendingMachine vendingMachine);
}
