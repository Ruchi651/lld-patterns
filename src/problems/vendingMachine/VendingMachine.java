package problems.vendingMachine;

import java.util.Map;
import java.util.HashMap;

public class VendingMachine {
    private VendingState currentState;
    private double currentBalance;
    private Map<String, Product> products;

    public VendingMachine() {
        this.currentBalance = 0.0;
        this.currentState = new IdleState(); // Initial state
        this.products = new HashMap<>();
    }

    public void setState(VendingState state) {
        this.currentState = state;
    }

    public Product getProduct(String productCode) {
        return products.get(productCode);
    }

    public void insertMoney(double amount) {
        currentState.insertMoney(this, amount);
    }

    public void setCurrentBalance(double amount) {
        this.currentBalance = amount;
    }

    public double getCurrentBalance() {
        return currentBalance;
    }

    public void addProduct(Product product) {
        products.put(product.getId(), product);
    }

    public void selectProduct(String productCode) {
        currentState.selectProduct(this, productCode);
    }

    public void dispenseProduct(String productCode) {
        currentState.dispenseProduct(this, productCode);
    }

    public void cancelTransaction() {
        currentState.cancelTransaction(this);
    }
}
