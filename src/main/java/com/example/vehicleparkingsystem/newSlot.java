// slot management
package com.example.vehicleparkingsystem;


import controllers.PremiumSlot;
import controllers.StandardSlot;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "newSlot", value = "/newSlot")
public class newSlot extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");


        String slotId = request.getParameter("slotId");

        String slotType = request.getParameter("slotType");


        String filePath = getServletContext().getRealPath("/data/slots.txt");



        System.out.println(filePath);


        if (slotType.equals("Standard")) {
            StandardSlot ps = new StandardSlot(slotId);
            ps.save(filePath);
        }
        else {
            PremiumSlot ps = new PremiumSlot(slotId);
            ps.save(filePath);
        }

        response.sendRedirect("slotManagement");


    }


}