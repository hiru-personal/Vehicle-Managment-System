// slot management
package com.example.vehicleparkingsystem;

import controllers.getReservations;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "slotManagement", value = "/slotManagement")
public class slotManagement extends HttpServlet {
    private String message;


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filePath = getServletContext().getRealPath("/data/slots.txt");

        getSlotes gslotes = new getSlotes();

//        List<String[]> slotList = gslotes.readSlotsFromFile(filePath);

        String[][] slotList = gslotes.stackReadSlotsFromFile(filePath);


        request.setAttribute("slots", slotList);

        try {
            RequestDispatcher dispatcher = request.getRequestDispatcher("slotManage.jsp");
            dispatcher.forward(request, response);
        } catch (ServletException e) {
            throw new IOException(e);
        }
    }


}