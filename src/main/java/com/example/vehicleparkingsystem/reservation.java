//Entry & Exit management
package com.example.vehicleparkingsystem;

import java.io.*;

import controllers.getReservations;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.util.Collections;
import java.util.List;

@WebServlet(name = "reservation", value = "/reservation")
public class reservation extends HttpServlet {
    private String message;


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filePath = getServletContext().getRealPath("/data/reserved.txt");

        getReservations getReserv = new getReservations();

        List<String[]> reservedList = getReserv.readgetReservFromFile(filePath);

        Collections.reverse(reservedList);

        request.setAttribute("reserved", reservedList);

        try {
            RequestDispatcher dispatcher = request.getRequestDispatcher("reserved.jsp");
            dispatcher.forward(request, response);
        } catch (ServletException e) {
            throw new IOException(e);
        }
    }


}