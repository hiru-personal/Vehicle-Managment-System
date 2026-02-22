<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Vehicle Parking System</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100">

<!-- Navbar -->
<nav class="bg-white shadow-md">
    <div class="container mx-auto px-4 py-4 flex justify-between items-center">
        <div class="text-xl font-bold text-blue-700">Vehicle Parking</div>
        <div class="space-x-6">
            <a href="" class="text-gray-700 hover:text-blue-600">Home</a>
            <a href="booking.jsp" class="text-gray-700 hover:text-blue-600">Reservation</a>
            <a href="#" class="text-gray-700 hover:text-blue-600">Contact</a>
            <a href="login.jsp" class="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700">Login</a>
        </div>
    </div>


</nav>

<!-- Hero Section -->
<section class="h-[85vh] bg-cover bg-center flex items-center justify-center" style="background-image: url('images/bg.jpg');">
    <div class="bg-black bg-opacity-50 text-white text-center p-8 rounded-lg">
        <h1 class="text-4xl md:text-5xl font-bold mb-4">Secure & Smart Vehicle Parking</h1>
        <p class="text-lg md:text-xl mb-6">Reserve your parking space in seconds</p>
        <a href="booking.jsp" class="bg-red-600 hover:bg-blue-700 text-white font-semibold py-3 px-6 rounded">
            Make a Reservation
        </a>
    </div>
</section>



<!-- Feedback Section -->
<div class="container mx-auto px-4 mt-12 max-w-xl mb-15">
    <h2 class="text-2xl font-bold text-gray-800 mb-4">We value your feedback</h2>
    <p class="text-gray-600 mb-6">Let us know what you think about our parking system</p>

    <form action="submitFeedback" method="post" class="space-y-4 bg-white p-6 rounded-lg shadow-md">
        <!-- Name -->
        <div>
            <label for="name" class="block text-sm font-medium text-gray-700">Your Name</label>
            <input type="text" id="name" name="name" required
                   class="mt-1 block w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-blue-500 focus:border-blue-500">
        </div>

        <!-- Email -->
        <div>
            <label for="email" class="block text-sm font-medium text-gray-700">Email</label>
            <input type="email" id="email" name="email" required
                   class="mt-1 block w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-blue-500 focus:border-blue-500">
        </div>

        <!-- Rating -->
        <div>
            <label for="rating" class="block text-sm font-medium text-gray-700">Rating</label>
            <select id="rating" name="rating"
                    class="mt-1 block w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-blue-500 focus:border-blue-500">
                <option value="" disabled selected>Select rating</option>
                <option value="5">Excellent - 5 ⭐</option>
                <option value="4">Very Good - 4 ⭐</option>
                <option value="3">Good - 3 ⭐</option>
                <option value="2">Fair - 2 ⭐</option>
                <option value="1">Poor - 1 ⭐</option>
            </select>
        </div>

        <!-- Message -->
        <div>
            <label for="message" class="block text-sm font-medium text-gray-700">Your Feedback</label>
            <textarea id="message" name="message" rows="4" required
                      class="mt-1 block w-full border border-gray-300 rounded-md px-4 py-2 focus:ring-blue-500 focus:border-blue-500"></textarea>
        </div>

        <!-- Submit Button -->
        <div class="flex justify-end">
            <button type="submit"
                    class="bg-blue-600 text-white px-6 py-2 rounded-md hover:bg-blue-700 transition">
                Submit Feedback
            </button>
        </div>
    </form>
</div>


</body>
</html>