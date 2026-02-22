//Entry & Exit management
package controllers;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class EntryLog {
    protected String name;
    protected String mobile;
    protected String vehicleNo;
    protected String entryTime;
    protected String slot;
    protected String term;

    public EntryLog(String name, String mobile, String vehicleNo, String entryTime, String slot, String term) {
        this.name = name;
        this.mobile = mobile;
        this.vehicleNo = vehicleNo;
        this.entryTime = entryTime;
        this.slot = slot;
        this.term = term;
    }

    // Save reservation entry
    public void save(String reservationFilePath, String slotFilePath) {
        changeStatus(slot, slotFilePath);  // Update slot status to false

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(reservationFilePath, true))) {
            writer.write(name + "," + mobile + "," + vehicleNo + "," + entryTime + "," + slot + "," + term);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error writing reservation: " + e.getMessage());
        }
    }

    // Mark selected slot as false
    public void changeStatus(String slotId, String slotFilePath) {
        List<String> updatedLines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(slotFilePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3 && parts[0].equals(slotId)) {
                    parts[2] = "false";
                    line = String.join(",", parts);
                }
                updatedLines.add(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading slot file: " + e.getMessage());
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(slotFilePath, false))) {
            for (String updatedLine : updatedLines) {
                bw.write(updatedLine);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing updated slot file: " + e.getMessage());
        }
    }
}
