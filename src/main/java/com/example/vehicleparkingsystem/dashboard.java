
// slot management
package com.example.vehicleparkingsystem;

import java.io.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;


@WebServlet(name = "dashboard", value = "/dashboard")
public class dashboard extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filePath = getServletContext().getRealPath("/data/slots.txt");

        getSlotes gslotes = new getSlotes();
        // Read slots from file

        // List<String[]> slotList = gslotes.readSlotsFromFile(filePath);

        String[][] slotList = gslotes.stackReadSlotsFromFile(filePath);

        request.setAttribute("slots", slotList);

        // Forward to JSP page
        try {
            RequestDispatcher dispatcher = request.getRequestDispatcher("dashboard.jsp");
            dispatcher.forward(request, response);
        } catch (ServletException e) {
            throw new IOException(e);
        }
    }
}