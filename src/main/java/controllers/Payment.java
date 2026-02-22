//Payment Management
package controllers;

public abstract class Payment {
    protected String paymentId;
    protected String amount;
    protected String method;
    protected String date;

    public Payment(String paymentId, String amount, String method, String date) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.method = method;
        this.date = date;
    }

    public abstract String processPayment();

    public String toCSV() {
        return paymentId + "," + amount + "," + method + "," + date;
    }
}
