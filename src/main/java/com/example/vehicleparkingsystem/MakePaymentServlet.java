//Payment Management
package com.example.vehicleparkingsystem;

import java.io.*;

import controllers.CardPayment;
import controllers.CashPayment;
import controllers.Payment;
import controllers.PaymentManager;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name = "makePayment", value = "/makePayment")
public class MakePaymentServlet extends HttpServlet {
    private String message;


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String paymentId = request.getParameter("paymentId");
        String amount = request.getParameter("amount");
        String method = request.getParameter("method");
        String date = request.getParameter("date");
        String cardNumber = request.getParameter("cardNumber");

        String filePath = getServletContext().getRealPath("/data/payments.txt");

        response.sendRedirect("paymentHistory.jsp");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String paymentId = request.getParameter("paymentId");
        String amount = request.getParameter("amount");
        String method = request.getParameter("method");
        String date = request.getParameter("date");
        String cardNumber = request.getParameter("cardNumber");

        // Input validation: avoid null or empty entries
        if (paymentId == null || amount == null || date == null || paymentId.isEmpty() || amount.isEmpty() || date.isEmpty()) {
            response.sendRedirect("payment.jsp?error=Missing required fields");
            return;
        }

        Payment payment;

        if ("Card".equals(method)) {
            if (cardNumber == null || cardNumber.isEmpty()) {
                response.sendRedirect("payment.jsp?error=Card number required");
                return;
            }
            payment = new CardPayment(paymentId, amount, date, cardNumber);
        } else {
            payment = new CashPayment(paymentId, amount, date);
        }

        String filePath = getServletContext().getRealPath("/data/payments.txt");
        PaymentManager manager = new PaymentManager(filePath);
        manager.savePayment(payment);

        response.sendRedirect("paymentSuccess.jsp");

//        response.sendRedirect("paymentHistory.jsp");
    }


}