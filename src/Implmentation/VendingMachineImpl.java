package Implmentation;

import states.*;

public class VendingMachineImpl {
    public NoCoinState noCoinState;
    public HasCoinState hasCoinState;
    public DispenseState dispenseState;
    public OutOfStockState outOfStockState;
    public MaintenanceState maintenanceState;
    public int count;
    public VendingMachineImpl(){
        noCoinState = new NoCoinState(this);
        hasCoinState = new HasCoinState(this);
        dispenseState = new DispenseState(this);
        outOfStockState = new OutOfStockState(this);
        maintenanceState = new MaintenanceState(this);
        currentState = noCoinState;
        count = 2;
    }
    VendingMachineInt  currentState;
    // set state
    public void setState(VendingMachineInt state){
        this.currentState = state;
    }
    public void insertCoin(){
        currentState.insertCoin();
    }
    public void selectItem(){
        currentState.selectItem();
    }
    public void dispense(){
        currentState.dispense();
    }

}
