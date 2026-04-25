package states;

import Implmentation.VendingMachineImpl;

public class NoCoinState implements VendingMachineInt{
    VendingMachineImpl vendingMachine;
    public NoCoinState(VendingMachineImpl vendingMachineImpl) {
        this.vendingMachine = vendingMachineImpl;
    }

    @Override
    public void insertCoin() {
        System.out.println("Inserting coin...");
        vendingMachine.setState(vendingMachine.hasCoinState);
    }

    @Override
    public void selectItem() {
        System.out.println("No Coin inserted...");
    }

    @Override
    public void dispense() {
        System.out.println("No Coin inserted...");
    }
}
