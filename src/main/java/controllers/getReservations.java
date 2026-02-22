package controllers;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class getReservations {
    public List<String[]> readgetReservFromFile(String filepath){
        List<String[]> reserved = new ArrayList<>();

        String filePath = filepath;
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    reserved.add(parts);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading reserved: " + e.getMessage());
        }

        return reserved;
    }
}
