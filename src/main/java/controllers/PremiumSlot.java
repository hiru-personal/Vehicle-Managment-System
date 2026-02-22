// slot management
package controllers;

public class PremiumSlot extends  ParkingSlot {

    public PremiumSlot(String slotId) {

        super(slotId, "Premium");
    }


    public void save(String filepath){
        super.save(filepath);
    }
}
