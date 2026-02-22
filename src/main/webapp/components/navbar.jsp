<!-- feedback branch -->
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Dashboard - Vehicle Parking System</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100">

<!-- Navbar -->
<nav class="bg-white shadow-md">
    <div class="container mx-auto px-4 py-4 flex justify-between items-center">
        <div class="text-xl font-bold text-blue-700">Vehicle Parking</div>
        <div class="space-x-6">
            <a href="dashboard" class="text-gray-700 hover:text-blue-600">Dashboard</a>
            <a href="manageUsers" class="text-gray-700 hover:text-blue-600">Users</a>
            <a href="slotManagement" class="text-gray-700 hover:text-blue-600">Slotes</a>
            <a href="Onlinereservation" class="text-gray-700 hover:text-blue-600">Reservations</a>
            <a href="reservation" class="text-gray-700 hover:text-blue-600">Entries</a>
            <a href="makePayment" class="text-gray-700 hover:text-blue-600">Payments</a>
            <a href="viewFeedback" class="text-gray-700 hover:text-blue-600">Feedback</a>
            <a href="index.jsp" class="bg-red-600 text-white px-4 py-2 rounded hover:bg-blue-700">Logout</a>
        </div>
    </div>
</nav>