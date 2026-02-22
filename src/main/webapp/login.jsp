
<%--User management--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Login - Vehicle Parking System</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <style>
        body {
            background-image: url('images/login.jpg');
            background-size: cover;
            background-position: center;
        }
        .glass {
            background: rgba(255, 255, 255, 0.1);
            backdrop-filter: blur(12px);
            -webkit-backdrop-filter: blur(12px);
            border: 1px solid rgba(255, 255, 255, 0.2);
        }
    </style>
</head>
<body class="min-h-screen flex items-center justify-center text-white">

<div class="glass p-8 rounded-2xl shadow-lg w-full max-w-md text-center">
    <h2 class="text-3xl font-bold mb-6">Welcome Back</h2>

    <form action="login" method="POST" class="space-y-4 text-left">
        <div>
            <label class="block text-sm mb-1" for="username">Username</label>
            <input type="text" id="username" name="username"
                   class="w-full px-4 py-2 rounded-lg bg-white bg-opacity-20 text-white placeholder-white focus:outline-none focus:ring-2 focus:ring-blue-400"
                   placeholder="Enter your username" >
        </div>

        <div>
            <label class="block text-sm mb-1" for="password">Password</label>
            <input type="password" id="password" name="password"
                   class="w-full px-4 py-2 rounded-lg bg-white bg-opacity-20 text-white placeholder-white focus:outline-none focus:ring-2 focus:ring-blue-400"
                   placeholder="Enter your password" >
        </div>

        <!-- Display error message if login fails -->
        <%
            String errorMessage = (String) request.getAttribute("errorMessage");
            if (errorMessage != null) {
        %>
        <p class="text-red-500 text-sm mt-2"><%= errorMessage %></p>
        <%
            }
        %>

        <button type="submit"
                class="w-full bg-blue-600 hover:bg-blue-700 transition py-2 rounded-lg font-semibold">
            Login
        </button>
    </form>
</div>

</body>
</html>
