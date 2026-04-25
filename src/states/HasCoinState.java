package states;

import Implmentation.VendingMachineImpl;

public class HasCoinState implements VendingMachineInt{
    VendingMachineImpl vendingMachine;
    public HasCoinState(VendingMachineImpl vendingMachine){
        this.vendingMachine = vendingMachine;
    }
    @Override
    public void insertCoin() {
        System.out.println("Coin has been inserted...");
    }

    @Override
    public void selectItem() {
        System.out.println("item selecting...");
        vendingMachine.setState(vendingMachine.dispenseState);
    }

    @Override
    public void dispense() {
        System.out.println("select items ..");
    }
}
