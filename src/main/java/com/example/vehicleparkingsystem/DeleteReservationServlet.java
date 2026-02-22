//Online Booking
package com.example.vehicleparkingsystem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/deleteReservation")
public class DeleteReservationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String vehicleNo = request.getParameter("vehicleNo"); // Get the vehicle number from the form

        String reservationsFilePath = getServletContext().getRealPath("/data/booking.txt"); // File path

        // Call method to delete the reservation
        boolean success = deleteReservationFromFile(reservationsFilePath, vehicleNo);

        // Redirect back to reservation list or show success/failure message
        if (success) {
            // Successful deletion, redirect to bookingDashboard.jsp
            response.sendRedirect("Onlinereservation");
        } else {
            // If there was an error deleting, you can show an error message or redirect
            response.sendRedirect("errorPage.jsp");  // You can create an error page
        }
    }

    // Method to delete the reservation based on the vehicle number
    private boolean deleteReservationFromFile(String filePath, String vehicleNo) {
        List<String> updatedLines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3 && !parts[2].equals(vehicleNo)) {  // Check vehicle number
                    updatedLines.add(line);  // Keep the line if it doesn't match the vehicle number
                } else {
                    found = true; // Found the reservation to delete
                }
            }

            // Only update the file if we found the reservation
            if (found) {
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
                    for (String updatedLine : updatedLines) {
                        bw.write(updatedLine);
                        bw.newLine();
                    }
                    return true; // Successfully deleted the reservation
                }
            } else {
                return false; // Vehicle number not found
            }

        } catch (IOException e) {
            e.printStackTrace();
            return false; // Error while reading or writing to file
        }
    }
}
