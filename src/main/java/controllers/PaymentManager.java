//Payment Management
package controllers;

import java.io.*;
import java.util.*;

public class PaymentManager {


        private final String filePath;

        public PaymentManager(String filePath) {
            this.filePath = filePath;
        }

        // Create
        public void savePayment(Payment payment) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
                writer.write(payment.toCSV());
                writer.newLine();
            } catch (IOException e) {
                System.err.println("Error saving payment: " + e.getMessage());
            }
        }

        // Read
        public List<String[]> getPayments() {
            List<String[]> payments = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    payments.add(line.split(","));
                }
            } catch (IOException e) {
                System.err.println("Error reading payments: " + e.getMessage());
            }
            return payments;
        }

        // Update
        public void updatePayment(String paymentId, String[] newDetails) {
            List<String[]> payments = getPayments();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
                for (String[] payment : payments) {
                    if (payment[0].equals(paymentId)) {
                        writer.write(String.join(",", newDetails));
                    } else {
                        writer.write(String.join(",", payment));
                    }
                    writer.newLine();
                }
            } catch (IOException e) {
                System.err.println("Error updating payment: " + e.getMessage());
            }
        }

        // Delete
        public void deletePayment(String paymentId) {
            List<String[]> payments = getPayments();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
                for (String[] payment : payments) {
                    if (!payment[0].equals(paymentId)) {
                        writer.write(String.join(",", payment));
                        writer.newLine();
                    }
                }
            } catch (IOException e) {
                System.err.println("Error deleting payment: " + e.getMessage());
            }
        }
    }

