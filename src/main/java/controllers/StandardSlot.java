// slot management
package controllers;

public class StandardSlot extends ParkingSlot{

    public StandardSlot(String slotId) {
        super(slotId, "Standard");  
    }

    public String getSlotType() {
        return "Standard";
    }

    public void save(String filepath){
        super.save(filepath);  
    }
}