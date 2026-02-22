//User management
package com.example.vehicleparkingsystem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final String USERS_FILE_PATH = "/data/users.txt"; // Path to your users.txt

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (isValidUser(username, password)) {
            // Redirect to a dashboard or logged-in page after successful login
            response.sendRedirect("dashboard");
        } else {
            // Show an error message on invalid login
            request.setAttribute("errorMessage", "Invalid username or password.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    private boolean isValidUser(String username, String password) {
        List<String[]> users = readUsersFromFile(getServletContext().getRealPath(USERS_FILE_PATH));
        for (String[] user : users) {
            if (user[0].equals(username) && user[1].equals(password)) {
                return true; // Username and password match
            }
        }
        return false; // No match found
    }

    private List<String[]> readUsersFromFile(String filePath) {
        List<String[]> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] user = line.split(",");
                users.add(user);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }
}
