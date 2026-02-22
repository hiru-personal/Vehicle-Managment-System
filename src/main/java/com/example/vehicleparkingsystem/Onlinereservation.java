//Online Booking
package com.example.vehicleparkingsystem;

import java.io.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "Onlinereservation", value = "/Onlinereservation")
public class Onlinereservation extends HttpServlet {
    private String message;



    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {



    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String filePath = getServletContext().getRealPath("/data/booking.txt");
        File dataFile = new File(filePath);

        List<String[]> reservations = new ArrayList<>();
        if (dataFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(dataFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] fields = line.split(",");
                    reservations.add(fields);
                }
            }
        }
        request.setAttribute("reservations", reservations);
        request.getRequestDispatcher("bookingDashboard.jsp").forward(request, response);
    }



}