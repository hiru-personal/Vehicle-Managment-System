
//Payment Management
package controllers;

public class CardPayment extends Payment {
    private String cardNumber;

    public CardPayment(String paymentId, String amount, String date, String cardNumber) {
        super(paymentId, amount, "Card", date);
        this.cardNumber = cardNumber;
    }

    @Override
    public String processPayment() {
        return "Processing card payment: " + amount + " using card ending in " + cardNumber.substring(cardNumber.length() - 4);
    }
}