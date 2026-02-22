//Payment Management
package controllers;


public class CashPayment extends Payment {
    public CashPayment(String paymentId, String amount, String date) {
        super(paymentId, amount, "Cash", date);
    }

    @Override
    public String processPayment() {
        return "Processing cash payment: " + amount;
    }
}