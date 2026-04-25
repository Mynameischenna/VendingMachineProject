package states;

import Implmentation.VendingMachineImpl;

public class DispenseState implements VendingMachineInt{
    VendingMachineImpl vendingMachine;
    public DispenseState(VendingMachineImpl vendingMachine){
        this.vendingMachine = vendingMachine;
    }
    @Override
    public void insertCoin() {
        System.out.println("coin already inserted");
    }

    @Override
    public void selectItem() {
        System.out.println("items already selected");
    }

    @Override
    public void dispense() {
        System.out.println("dispensing ..");
        vendingMachine.count --;

        if (vendingMachine.count == 0){
            vendingMachine.setState(vendingMachine.outOfStockState);
        } else {
            vendingMachine.setState(vendingMachine.noCoinState);
        }

    }
}
