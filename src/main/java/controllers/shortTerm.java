//Entry & Exit management
package controllers;

public class shortTerm extends EntryLog{
    public shortTerm(String name, String mobile, String vehicleNo, String formattedTime, String slot) {
        super(name, mobile, vehicleNo, formattedTime, slot, "Short Term");
    }
    public void save(String filepath, String slotFilePath){
        super.save(filepath, slotFilePath);
    }



}
