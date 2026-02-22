
// feedback brach
package com.example.vehicleparkingsystem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/deleteFeedback")
public class deleteFeedback extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String timestamp = request.getParameter("timestamp");
        String email = request.getParameter("email");

        if (timestamp == null || email == null || timestamp.trim().isEmpty() || email.trim().isEmpty()) {
            response.sendRedirect("errorPage.jsp");
            return;
        }

        String filePath = getServletContext().getRealPath("/data/feedback.txt");


        System.out.println(email);

        boolean success = deleteFeedbackEntry(filePath, timestamp, email);

        if (success) {
            response.sendRedirect("viewFeedback"); // your servlet/JSP that lists feedback
        } else {
            response.sendRedirect("errorPage.jsp");
        }
    }

    private boolean deleteFeedbackEntry(String filePath, String timestamp, String email) {
        List<String> updatedLines = new ArrayList<>();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");

                if (parts.length >= 3) {
                    String timestampPart = parts[0].trim(); // e.g., "2025-05-01 21:16:37"
                    String emailPart = parts[2].trim();     // e.g., "Email: zasefewo@mailinator.com"

                    boolean timestampMatch = timestampPart.equals(timestamp);
                    boolean emailMatch = emailPart.equals(email);

                    if (!(timestampMatch && emailMatch)) {
                        updatedLines.add(line);  // keep this line
                    } else {
                        found = true;  // mark this line for deletion
                    }
                } else {
                    // malformed line? keep it
                    updatedLines.add(line);
                }
            }


            if (found) {
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
                    for (String updatedLine : updatedLines) {
                        bw.write(updatedLine);
                        bw.newLine();
                    }
                }
                return true;
            } else {
                return false; // no matching feedback found
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
