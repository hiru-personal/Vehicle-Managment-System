<%--Payment Manage--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@include file="components/navbar.jsp" %>

<div class="max-w-md mx-auto mt-10 bg-white p-8 rounded-lg shadow">
    <h2 class="text-2xl font-bold text-gray-800 mb-6">Make a Payment</h2>

    <form action="makePayment" method="post" class="space-y-4">
        <div>
            <label for="paymentId" class="block text-sm font-medium text-gray-700">Payment ID</label>
            <input type="text" id="paymentId" name="paymentId" required
                   class="mt-1 w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500">
        </div>

        <div>
            <label for="amount" class="block text-sm font-medium text-gray-700">Amount</label>
            <input type="text" id="amount" name="amount" required
                   class="mt-1 w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500">
        </div>

        <div>
            <label for="method" class="block text-sm font-medium text-gray-700">Payment Method</label>
            <select id="method" name="method"
                    class="mt-1 w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500">
                <option value="Cash">Cash</option>
                <option value="Card">Card</option>
            </select>
        </div>

        <div>
            <label for="cardNumber" class="block text-sm font-medium text-gray-700">Card Number (if Card)</label>
            <input type="text" id="cardNumber" name="cardNumber"
                   class="mt-1 w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500">
        </div>

        <div>
            <label for="date" class="block text-sm font-medium text-gray-700">Payment Date & Time</label>
            <input type="datetime-local" id="date" name="date" required
                   class="mt-1 w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500">
        </div>

        <div class="flex justify-end">
            <button type="submit"
                    class="bg-blue-600 text-white px-6 py-2 rounded-lg hover:bg-blue-700 transition">
                Pay
            </button>
        </div>
    </form>
</div>

<%@include file="components/footer.jsp"%>
