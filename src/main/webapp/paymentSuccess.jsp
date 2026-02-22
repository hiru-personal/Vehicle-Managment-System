<%--Payment Manage--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@include file="components/navbar.jsp"%>

<div class="min-h-screen flex items-center justify-center bg-gray-100">
    <div class="bg-white p-10 rounded-lg shadow-lg text-center">
        <div class="flex justify-center mb-4">
            <svg class="h-16 w-16 text-green-500" fill="none" stroke="currentColor" stroke-width="2"
                 viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round"
                      d="M9 12l2 2l4 -4m6 2a10 10 0 1 1 -20 0a10 10 0 0 1 20 0z" />
            </svg>
        </div>

        <h1 class="text-2xl font-bold text-green-600 mb-2">Payment Successful!</h1>
        <p class="text-gray-600 mb-4">Payment has been processed successfully.</p>

        <a href="makePayment"
           class="inline-block mt-4 bg-blue-600 text-white px-6 py-2 rounded-lg hover:bg-blue-700 transition">
            Continue
        </a>
    </div>
</div>
<%@include file="components/footer.jsp"%>
