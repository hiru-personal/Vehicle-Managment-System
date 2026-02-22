//Online Booking
package com.example.vehicleparkingsystem;

import java.io.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "booking", value = "/booking")
public class booking extends HttpServlet {
    private String message;



    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get form parameters
        String name = request.getParameter("name");
        String mobile = request.getParameter("mobile");
        String vehicleNo = request.getParameter("vehicleNo");
        String dateTime = request.getParameter("datetime");
        String type = request.getParameter("type");
        String term = request.getParameter("term");

        // Validate simple null check
        if (name != null && mobile != null && vehicleNo != null && dateTime != null && type != null && term != null) {
            // Get file path in /data directory
            String filePath = getServletContext().getRealPath("/data/booking.txt");
            File dataFile = new File(filePath);


            // Append data to file
            try (FileWriter fw = new FileWriter(dataFile, true);
                 BufferedWriter bw = new BufferedWriter(fw);
                 PrintWriter out = new PrintWriter(bw)) {
                out.println(name + "," + mobile + "," + vehicleNo + "," + dateTime + "," + type + "," + term);
                request.setAttribute("message", "Reservation saved successfully!");
            } catch (IOException e) {
                request.setAttribute("message", "Error saving reservation: " + e.getMessage());
            }
        } else {
            request.setAttribute("message", "All fields are required.");
        }

        // Forward back to the JSP page
        response.sendRedirect("index.jsp");


    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

    }


}