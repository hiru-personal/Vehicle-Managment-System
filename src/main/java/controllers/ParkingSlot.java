
// slot management
package controllers;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ParkingSlot {
    protected String slot_id;
    protected  String type;  // Premium and Standard

    public ParkingSlot(String p_slot_id,  String p_type) {
        this.slot_id = p_slot_id;
        this.type = p_type;
    }

    public String getSlot_id() {
        return slot_id;
    }



    public void save(String filePath) {
         // adjust path if needed depending on deployment

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.write(slot_id  + "," + type + ",true" + ",active");
            bw.newLine();

        } catch (IOException e) {
            System.err.println("Error saving slot: " + e.getMessage());
        }
    }
}
