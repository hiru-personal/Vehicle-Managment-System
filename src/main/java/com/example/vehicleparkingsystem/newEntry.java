//Entry & Exit management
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

import java.util.List;

@WebServlet(name = "newEntry", value = "/newEntry")
public class newEntry extends HttpServlet {
    private String message;

    public void init() {
        String filePath = getServletContext().getRealPath("/data/slots.txt");
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        String filePath = getServletContext().getRealPath("/data/slots.txt");

        getSlotes gslotes = new getSlotes();
        List<String[]> slotList = gslotes.readSlotsFromFile(filePath);
        request.setAttribute("slots", slotList);

        request.getRequestDispatcher("newEntry.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        // Read form parameters
        String name = request.getParameter("name");
        String mobile = request.getParameter("mobile");
        String vehicleNo = request.getParameter("vehicleNo");
        String entryTime = request.getParameter("entryTime");
        String slot = request.getParameter("slot");
        String term = request.getParameter("term");

        // Format entry time if needed
        String formattedTime = entryTime;
        try {
            LocalDateTime dt = LocalDateTime.parse(entryTime);
            formattedTime = dt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        } catch (Exception e) {
            // keep original if parse fails
        }
        String filePath = getServletContext().getRealPath("/data/reserved.txt");
        String slotFilePath = getServletContext().getRealPath("/data/slots.txt");

        if ("Short Term".equals(term)) {
            shortTerm newEntry = new shortTerm(name, mobile, vehicleNo, entryTime, slot);

            newEntry.save(filePath, slotFilePath);
        }

        else {
            longTerm newEntry = new longTerm(name, mobile, vehicleNo, entryTime, slot);

            newEntry.save( filePath, slotFilePath);
        }



        response.sendRedirect("dashboard");
    }

}