package states;

import Implmentation.VendingMachineImpl;

public class OutOfStockState implements VendingMachineInt{
    VendingMachineImpl vendingMachine;
    public OutOfStockState(VendingMachineImpl vendingMachine) {
        this.vendingMachine = vendingMachine;
    }
    @Override
    public void insertCoin() {
        System.out.println("item out of stock");
    }

    @Override
    public void selectItem() {
        System.out.println("item out of stock");
    }

    @Override
    public void dispense() {
        System.out.println("item out of stock");
    }
}
