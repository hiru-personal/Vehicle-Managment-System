// feedback brach
package com.example.vehicleparkingsystem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/submitFeedback")
public class SubmitFeedbackServlet extends HttpServlet {




    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String FILE_NAME = getServletContext().getRealPath("/data/feedback.txt");


        // Get parameters from form
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String rating = request.getParameter("rating");
        String message = request.getParameter("message");

        // Timestamp
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        // Prepare feedback line
        String feedbackEntry = String.join("|",
                timestamp, name, email, rating, message
        );


        // Ensure directories exist
        File file = new File(FILE_NAME);
        file.getParentFile().mkdirs();

        // Append feedback to file
        try (FileWriter writer = new FileWriter(file, true);
             BufferedWriter bw = new BufferedWriter(writer)) {
            bw.write(feedbackEntry);
            bw.newLine();
        }

        // Redirect to thank-you or back to form
        response.sendRedirect("thankyou.jsp");  // Or redirect back with message
    }
}
