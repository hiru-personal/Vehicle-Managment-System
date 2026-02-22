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

@WebServlet(name = "updateReservation", value = "/updateReservation")
public class UpdateReservationServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String oldVehicleNo = request.getParameter("oldVehicleNo");
        String name = request.getParameter("name");
        String mobile = request.getParameter("mobile");
        String vehicleNo = request.getParameter("vehicleNo");
        String entryTime = request.getParameter("entryTime");
        String type = request.getParameter("type");
        String term = request.getParameter("term");

        // File path
        String filePath = getServletContext().getRealPath("/data/booking.txt");

        // Read reservations
        List<String[]> reservations = readReservationsFromFile(filePath);
        List<String[]> updatedReservations = new ArrayList<>();

        for (String[] reservation : reservations) {
            if (reservation[2].equals(oldVehicleNo)) {
                // Update the reservation with new values
                reservation[0] = name;
                reservation[1] = mobile;
                reservation[2] = vehicleNo;
                reservation[3] = entryTime;
                reservation[4] = type;
                reservation[5] = term;
            }
            updatedReservations.add(reservation);
        }

        // Write updated reservations back to file
        writeReservationsToFile(filePath, updatedReservations);

        response.sendRedirect("Onlinereservation");
    }

    private List<String[]> readReservationsFromFile(String filePath) {
        List<String[]> reservations = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                reservations.add(line.split(","));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return reservations;
    }

    private void writeReservationsToFile(String filePath, List<String[]> updatedReservations) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (String[] reservation : updatedReservations) {
                bw.write(String.join(",", reservation));
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
