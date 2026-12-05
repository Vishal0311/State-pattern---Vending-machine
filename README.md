# Vending Machine — State Design Pattern

## 1. Problem Statement

Design and implement a vending machine that sells products such as snacks and beverages.

The vending machine should change its behaviour based on its current state. For example, a user cannot select a product before inserting money, cannot purchase an unavailable product, and cannot insert money while a product is being dispensed.

Implement the system using the **State Design Pattern** to avoid complex conditional logic and make the machine extensible.

## 2. Functional Requirements

1. The machine should maintain a list of available products and their quantities.
2. A user should be able to insert money.
3. A user should be able to select a product.
4. The machine should validate whether:
   - The selected product exists.
   - The product is in stock.
   - The inserted amount is sufficient.
5. The machine should dispense the selected product after successful payment.
6. The machine should return to the idle state after dispensing.
7. The user should be able to request a refund before dispensing.
8. The machine should reject invalid operations based on its current state.

## 3. Machine States

### IdleState
- Initial state of the vending machine.
- Accepts money.
- Does not allow product selection.
- Allows no dispensing operation.

### HasMoneyState
- Indicates that money has been inserted.
- Allows product selection.
- Allows additional money if supported by the design.
- Allows refund.
- Does not allow dispensing before a valid product selection.

### DispensingState
- Dispenses the selected product.
- Prevents new purchases while dispensing.
- Transitions back to IdleState after successful dispensing.

### OutOfStockState
- Indicates that no products are available.
- Rejects purchase requests.
- Allows the machine to return to IdleState when stock is replenished.

### MaintenanceState (Future Extension)
- Indicates that the machine is under maintenance.
- Rejects normal customer operations.
- Can transition back to IdleState when maintenance is completed.

## 4. Design Requirements

1. Create a common `VendingState` interface.
2. Implement each state as a separate class.
3. The `VendingMachine` should maintain a reference to its current state.
4. The `VendingMachine` should delegate operations to the current state.
5. Concrete states should decide when state transitions are required.
6. Avoid `if-else` or `instanceof` checks in `VendingMachine` to identify concrete states.
7. Use constructor injection or a separate factory/configuration class to manage dependencies.
8. Adding a new state should not require modifying existing state implementations.

## 5. Expected Class Structure

- `VendingMachine`
- `VendingState`
- `IdleState`
- `HasMoneyState`
- `DispensingState`
- `OutOfStockState`
- `MaintenanceState`
- `Product`
- `Inventory`
- `VendingMachineFactory` (optional)

## 6. Example Scenarios

| Scenario | Expected Behaviour |
|---|---|
| Insert money while idle | Accept money |
| Select product while idle | Prompt user to insert money |
| Select available product with sufficient money | Start dispensing |
| Select unavailable product | Reject selection |
| Insert money while dispensing | Reject operation |
| Refund while holding money | Return inserted amount |
| Dispensing completed | Return to IdleState |
| Machine enters maintenance | Reject customer operations |

## 7. Non-Functional Requirements

- Keep state-specific behaviour encapsulated.
- Maintain low coupling between the vending machine and concrete states.
- Make the design extensible and testable.
- Follow SOLID principles where applicable.

## 8. Out of Scope

For this exercise, we will not implement:
- Real payment gateway integration.
- Hardware communication.
- Persistent storage.
- Distributed inventory management.
- Concurrent customer transactions.

## 9. Learning Objective

Demonstrate how the State Design Pattern replaces state-dependent conditional logic with polymorphism and encapsulated state transitions.
