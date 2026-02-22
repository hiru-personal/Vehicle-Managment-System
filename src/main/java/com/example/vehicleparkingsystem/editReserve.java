//Online Booking
package com.example.vehicleparkingsystem;

import controllers.longTerm;
import controllers.shortTerm;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.io.IOException;

import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "editReserve", value = "/editReserve")
public class editReserve extends HttpServlet {
    private String message;

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        String filePath = getServletContext().getRealPath("/data/slots.txt");
        String reserveFilePath = getServletContext().getRealPath("/data/reserved.txt");

        String vehicleNo = request.getParameter("vehicleNo");
        if (vehicleNo == null || vehicleNo.isEmpty()) {
            response.sendRedirect("dashboard");
            return;
        }

        getSlotes gslotes = new getSlotes();
        List<String[]> slotList = gslotes.readSlotsFromFile(filePath);
        request.setAttribute("slots", slotList);

        // Read reserved.txt to find the entry by slot number
        try (BufferedReader br = new BufferedReader(new FileReader(reserveFilePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6 && parts[2].equals(vehicleNo)) {
                    // Found reservation: name,mobile,vehicleNo,entryTime,slot,term
                    request.setAttribute("name", parts[0]);
                    request.setAttribute("mobile", parts[1]);
                    request.setAttribute("vehicleNo", parts[2]);
                    request.setAttribute("entryTime", parts[3]);
                    request.setAttribute("slot", parts[4]);
                    request.setAttribute("term", parts[5]);
                    if (parts.length > 6 && parts[6] != null) {
                        request.setAttribute("exitTime", parts[6]);
                    } else {
                        // You can set a default value or leave it unset if parts[6] is null
                        request.setAttribute("exitTime", "Default Exit Time"); // or null, depending on your needs
                    }
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading reserved.txt: " + e.getMessage());
        }
        request.getRequestDispatcher("editReserve.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String oldSlotId = request.getParameter("oldId");
        String name = request.getParameter("name");
        String mobile = request.getParameter("mobile");
        String vehicleNo = request.getParameter("vehicleNo");
        String entryTime = request.getParameter("entryTime");
        String newSlotId = request.getParameter("slot");
        String term = request.getParameter("term");
        String exitTime = request.getParameter("exitTime");


        String reservedFilePath = getServletContext().getRealPath("/data/reserved.txt");
        String slotsFilePath = getServletContext().getRealPath("/data/slots.txt");


        if ("".equals(exitTime)) {

            boolean isExit = true;
        }
        else {
            updateSlotStatus(slotsFilePath, newSlotId, "true");
            boolean isExit = false;
        }


        File reservedFile = new File(reservedFilePath);
        List<String> updatedReservations = new ArrayList<>();

        // Step 1: Update the reservation record
        try (BufferedReader reader = new BufferedReader(new FileReader(reservedFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6 && parts[2].equals(oldSlotId)) {
                    // This is the line to update
                    String updatedLine = name + "," + mobile + "," + vehicleNo + "," + entryTime + "," + newSlotId + "," + term + "," + exitTime;
                    updatedReservations.add(updatedLine);
                } else {
                    updatedReservations.add(line);
                }
            }
        }

        // Step 2: Save the updated reservation file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(reservedFile, false))) {
            for (String updatedLine : updatedReservations) {
                writer.write(updatedLine);
                writer.newLine();
            }
        }

        // Step 3: Update slot statuses if changed
        if (!oldSlotId.equals(newSlotId)) {

//            updateSlotStatus(slotsFilePath, newSlotId, "false"); // Occupy new slot
        }

        response.sendRedirect("reservation");
    }

    public void updateSlotStatus(String filePath, String slotId, String newStatus) {
        List<String> updatedLines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3 && parts[0].equals(slotId)) {
                    parts[2] = newStatus; // update status
                    line = String.join(",", parts);
                }
                updatedLines.add(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading slots.txt: " + e.getMessage());
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, false))) {
            for (String updatedLine : updatedLines) {
                bw.write(updatedLine);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing slots.txt: " + e.getMessage());
        }
    }


}