//Entry & Exit management
package com.example.vehicleparkingsystem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.*;
import java.util.ArrayList;
import java.util.List;


@WebServlet(name = "editReservation", value = "/editReservation")
public class EditReservationServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String vehicleNo = request.getParameter("vehicleNo");

        // File path to your bookings data
        String filePath = getServletContext().getRealPath("/data/booking.txt");

        // Read reservations from file
        List<String[]> reservations = readReservationsFromFile(filePath);
        String[] reservationToEdit = null;

        // Find the reservation with the matching vehicleNo
        for (String[] reservation : reservations) {
            if (reservation[2].equals(vehicleNo)) {
                reservationToEdit = reservation;
                break;
            }
        }

        // Set the reservation details in request attributes
        if (reservationToEdit != null) {
            request.setAttribute("reservation", reservationToEdit);
        }

        // Forward to edit reservation page
        request.getRequestDispatcher("/editReservation.jsp").forward(request, response);
    }

    private List<String[]> readReservationsFromFile(String filePath) {
        List<String[]> reservations = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                reservations.add(parts);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return reservations;
    }
}
