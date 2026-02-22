
// slot management
package com.example.vehicleparkingsystem;

import controllers.QuickSort;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "avalibleSlotes", value = "/avalibleSlotes")
public class avalibleSlotes extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String filePath = getServletContext().getRealPath("/data/slots.txt");

        getSlotes getslts = new getSlotes();

        List<Integer> avalibleslotList = getslts.getFreeSlots(filePath);


        QuickSort qs = new QuickSort();


        System.out.println("Original array:");
        qs.printArray(avalibleslotList);

        qs.quickSort(avalibleslotList, 0, avalibleslotList.size() - 1);

        System.out.println("\nSorted array:");
        qs.printArray(avalibleslotList);


        request.setAttribute("slots", avalibleslotList);

        // Forward to JSP page
        try {
            RequestDispatcher dispatcher = request.getRequestDispatcher("avalibleSlotes.jsp");
            dispatcher.forward(request, response);
        } catch (ServletException e) {
            throw new IOException(e);
        }
    }
}