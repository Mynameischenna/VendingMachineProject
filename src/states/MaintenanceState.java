package states;

import Implmentation.VendingMachineImpl;

public class MaintenanceState implements VendingMachineInt{
    VendingMachineImpl vendingMachine;
    public MaintenanceState(VendingMachineImpl vendingMachine) {
        this.vendingMachine = vendingMachine;
    }
    @Override
    public void insertCoin() {
        System.out.println("under Maintenance");
    }

    @Override
    public void selectItem() {
        System.out.println("under Maintenance");
    }

    @Override
    public void dispense() {
        System.out.println("under Maintenance");
    }
}
