<!-- feedback branch -->
<%@ page contentType="text/html;charset=UTF-8" language="java" %>


<!-- Tailwind CDN (only if not already included globally) -->
<link href="https://cdn.jsdelivr.net/npm/tailwindcss@2.2.19/dist/tailwind.min.css" rel="stylesheet">

<!-- Thank You Message -->
<div class="min-h-screen flex items-center justify-center bg-gray-100">
    <div class="bg-white p-10 rounded-lg shadow-lg text-center">
        <!-- Success Icon -->
        <div class="flex justify-center mb-4">
            <svg class="h-16 w-16 text-green-500" fill="none" stroke="currentColor" stroke-width="2"
                 viewBox="0 0 24 24">
                <path stroke-linecap="round" stroke-linejoin="round"
                      d="M9 12l2 2l4 -4m6 2a10 10 0 1 1 -20 0a10 10 0 0 1 20 0z" />
            </svg>
        </div>

        <h1 class="text-2xl font-bold text-gray-800 mb-2">Thank You!</h1>
        <p class="text-gray-600 mb-4">Your feedback has been received. We appreciate your input!</p>

        <a href="index.jsp"
           class="inline-block mt-4 bg-blue-600 text-white px-6 py-2 rounded-lg hover:bg-blue-700 transition">
            Back to Home
        </a>
    </div>
</div>
