//Entry & Exit management
package controllers;

public class longTerm extends EntryLog{
    public longTerm(String name, String mobile, String vehicleNo, String formattedTime, String slot) {
        super(name, mobile, vehicleNo, formattedTime, slot, "Long Term");
    }

    public void save(String filepath, String slotFilePath){
        super.save(filepath,slotFilePath);
    }
}
