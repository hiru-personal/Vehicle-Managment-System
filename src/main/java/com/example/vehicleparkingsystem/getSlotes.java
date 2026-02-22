
// slot management
package com.example.vehicleparkingsystem;

import controllers.stack;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class getSlotes {
    public List<String[]> readSlotsFromFile(String filePath) {
        List<String[]> slots = new ArrayList<>();



        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3 && parts[3].equals("active")) {

                    slots.add(parts);  // [slotId, slotName, slotType]
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading slots: " + e.getMessage());
        }

        return slots;

    }



    public String[][] stackReadSlotsFromFile(String filePath) {

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            stack stck = new stack(100);

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    stck.push(parts);
                }
            }

            return stck.getStack();
        } catch (IOException e) {
            System.err.println("Error reading slots: " + e.getMessage());
        }


        return null;
    }


    public List<Integer> getFreeSlots(String filePath) {
        List<Integer> slots = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3 && parts[2].equals("true") && parts[3].equals("active"))
                {
                    try {
                        int slotId = Integer.parseInt(parts[0]);
                        slots.add(slotId);
                    } catch (NumberFormatException e) {
                        System.err.println("Invalid slot ID: " + parts[0]);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading slots: " + e.getMessage());
        }

        return slots;
    }

}
