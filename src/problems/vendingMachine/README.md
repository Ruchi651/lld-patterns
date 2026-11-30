## Requirements

1. Vending machine with n slots 
2. Each slot with slot Id, item id, item name, capacity, price
3. State Design Pattern

idle state --insert money-->hasMoney

hasMoney --selectProduct--> dispense (if enough)

hasMoney --selectProduct--> hasMoney

hasMoney --cancel--> idle(Refund)

Dispense --dispenseDone--> idle ( or out of stock )

4. Payement - Strategy Pattern 