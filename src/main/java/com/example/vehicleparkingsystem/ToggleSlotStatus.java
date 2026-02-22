// slot management
package com.example.vehicleparkingsystem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/toggleSlotStatus")
public class ToggleSlotStatus extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String slotId = request.getParameter("slotId");
        String filePath = getServletContext().getRealPath("/data/slots.txt");

        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(slotId)) {
                    // Toggle the status (assuming it's in parts[3])
                    parts[3] = "active".equals(parts[3]) ? "inactive" : "active";
                    line = String.join(",", parts);
                }
                lines.add(line);
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (String l : lines) {
                writer.write(l);
                writer.newLine();
            }
        }

        response.sendRedirect("slotManagement"); // redirect back to the JSP page
    }
}

