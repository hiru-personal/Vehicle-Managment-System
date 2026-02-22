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

@WebServlet("/manageUsers")
public class UserServlet extends HttpServlet {

    private static final String USERS_FILE_PATH = "/data/users.txt";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<String[]> users = readUsersFromFile(getServletContext().getRealPath(USERS_FILE_PATH));
        request.setAttribute("users", users);  // Pass the users list to the JSP
        request.getRequestDispatcher("manageUsers.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            String name = request.getParameter("name");
            String password = request.getParameter("password");
            addUserToFile(name, password);
            response.sendRedirect("manageUsers"); // Use relative URL for redirection
        } else if ("delete".equals(action)) {
            String name = request.getParameter("name");
            deleteUserFromFile(name);
            response.sendRedirect("manageUsers"); // Use relative URL for redirection
        }
    }

    private void addUserToFile(String name, String password) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(getServletContext().getRealPath(USERS_FILE_PATH), true))) {
            bw.write(name + "," + password);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void deleteUserFromFile(String name) {
        List<String> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(getServletContext().getRealPath(USERS_FILE_PATH)))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.startsWith(name + ",")) {
                    users.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(getServletContext().getRealPath(USERS_FILE_PATH)))) {
            for (String user : users) {
                bw.write(user);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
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
