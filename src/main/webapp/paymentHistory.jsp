<%--Payment Management--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="controllers.PaymentManager" %>
<%@ page import="java.util.*" %>

<%@ include file="components/navbar.jsp"%>
<%
  PaymentManager manager = new PaymentManager(application.getRealPath("/data/payments.txt"));
  List<String[]> payments = manager.getPayments();
%>
<div class="container mx-auto px-4 py-8">
  <!-- Page Title and Button -->
  <div class="flex items-center justify-between mb-6">
    <h1 class="text-2xl font-bold text-gray-800">Payment History</h1>
    <a href="payment.jsp" class="bg-blue-600 text-white px-4 py-2 rounded-lg hover:bg-blue-700 transition">
      + New Payment
    </a>
  </div>

  <!-- Payment Table -->
  <div class="overflow-x-auto bg-white rounded-lg shadow">
    <table class="min-w-full divide-y divide-gray-200">
      <thead class="bg-gray-100">
      <tr>
        <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">ID</th>
        <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Amount</th>
        <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Method</th>
        <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Date</th>
      </tr>
      </thead>
      <tbody class="bg-white divide-y divide-gray-200">
      <% if (payments != null && !payments.isEmpty()) {
        for (String[] p : payments) {
      %>
      <tr>
        <td class="px-6 py-4 whitespace-nowrap"><%= p[0] %></td>
        <td class="px-6 py-4 whitespace-nowrap text-green-700 font-semibold">Rs. <%= p[1] %></td>
        <td class="px-6 py-4 whitespace-nowrap"><%= p[2] %></td>
        <td class="px-6 py-4 whitespace-nowrap"><%= p[3] %></td>
      </tr>
      <% } } else { %>
      <tr>
        <td colspan="4" class="px-6 py-4 text-center text-gray-500">No payment records found.</td>
      </tr>
      <% } %>
      </tbody>
    </table>
  </div>
</div>

<%@ include file="components/footer.jsp"%>