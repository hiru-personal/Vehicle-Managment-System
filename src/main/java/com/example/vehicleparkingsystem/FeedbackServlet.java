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

@WebServlet("/viewFeedback")
public class FeedbackServlet extends HttpServlet {

    // Path to feedback.txt
    private static final String FEEDBACK_FILE_PATH = "/data/feedback.txt";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get the file path in the context of the application
        String feedbackFilePath = getServletContext().getRealPath(FEEDBACK_FILE_PATH);


        List<String[]> feedbackList  = readFeedbackFromFile(feedbackFilePath);


        request.setAttribute("feedbackList", feedbackList);

       
        request.getRequestDispatcher("viewFeedback.jsp").forward(request, response);
    }

    // Method to read the feedback.txt file and return a list of feedback entries
    private List<String[]> readFeedbackFromFile(String filePath) {
        List<String[]> feedbackList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Assuming each line is separated by '|', and the format is: Name | Email | Rating | Message
                String[] parts = line.split("\\|");
                if (parts.length > 1) {
                    feedbackList.add(parts); // Add to the list if the format is correct
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return feedbackList;
    }
}
