import Implmentation.VendingMachineImpl;

public class Main {
    public static void main(String[] args) {
        VendingMachineImpl vendingMachine = new VendingMachineImpl();
        vendingMachine.insertCoin();
        vendingMachine.selectItem();
        vendingMachine.dispense();
        System.out.println( vendingMachine.count);
        vendingMachine.setState(vendingMachine.maintenanceState);
        vendingMachine.insertCoin();
        vendingMachine.selectItem();
        vendingMachine.dispense();
        System.out.println( vendingMachine.count);

        vendingMachine.insertCoin();

    }
}