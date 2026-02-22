<%--Online Booking--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Vehicle Parking Reservation</title>
    <link href="https://cdn.jsdelivr.net/npm/tailwindcss@^2/dist/tailwind.min.css" rel="stylesheet">
</head>
<body class="bg-gray-100">
<div class="container mx-auto p-6">
    <h1 class="text-2xl font-bold mb-4">Online Parking Reservation</h1>
    <div class="max-w-md mx-auto bg-white shadow-md rounded px-8 pt-6 pb-8 mb-4">
<%--        <c:if test="${not empty message}">--%>
<%--            <div class="mb-4 p-3 rounded--%>
<%--                <c:choose>--%>
<%--                    <c:when test="${message contains 'successfully'}">bg-green-100 text-green-700</c:when>--%>
<%--                    <c:otherwise>bg-red-100 text-red-700</c:otherwise>--%>
<%--                </c:choose>--%>
<%--            ">--%>
<%--                    ${message}--%>
<%--            </div>--%>
<%--        </c:if>--%>

<%--        <% if (message != null) { %>--%>
<%--        <div class="mb-4 p-4 rounded <%= (message.startsWith("Error") ? "bg-red-200 text-red-800" : "bg-green-200 text-green-800") %>">--%>
<%--            <%= message %>--%>
<%--        </div>--%>
<%--        <% } %>--%>
        <form action="booking" method="post">
            <div class="mb-4">
                <label for="name" class="block text-gray-700 text-sm font-bold mb-2">Name</label>
                <input id="name" name="name" type="text" required
                       class="shadow appearance-none border rounded w-full py-2 px-3 leading-tight focus:outline-none focus:shadow-outline"/>
            </div>
            <div class="mb-4">
                <label for="mobile" class="block text-gray-700 text-sm font-bold mb-2">Mobile</label>
                <input id="mobile" name="mobile" type="tel" required
                       class="shadow appearance-none border rounded w-full py-2 px-3 leading-tight focus:outline-none focus:shadow-outline"/>
            </div>
            <div class="mb-4">
                <label for="vehicleNo" class="block text-gray-700 text-sm font-bold mb-2">Vehicle No</label>
                <input id="vehicleNo" name="vehicleNo" type="text" required
                       class="shadow appearance-none border rounded w-full py-2 px-3 leading-tight focus:outline-none focus:shadow-outline"/>
            </div>
            <div class="mb-4">
                <label for="datetime" class="block text-gray-700 text-sm font-bold mb-2">Date & Time</label>
                <input id="datetime" name="datetime" type="datetime-local" required
                       class="shadow appearance-none border rounded w-full py-2 px-3 leading-tight focus:outline-none focus:shadow-outline"/>
            </div>
            <div class="mb-4">
                <label for="type" class="block text-gray-700 text-sm font-bold mb-2">Type</label>
                <select id="type" name="type" required
                        class="shadow appearance-none border rounded w-full py-2 px-3 leading-tight focus:outline-none focus:shadow-outline">
                    <option value="">-- Select Type --</option>
                    <option value="standard">Standard</option>
                    <option value="premium">Premium</option>
                </select>
            </div>
            <div class="mb-6">
                <label for="term" class="block text-gray-700 text-sm font-bold mb-2">Term</label>
                <select id="term" name="term" required
                        class="shadow appearance-none border rounded w-full py-2 px-3 leading-tight focus:outline-none focus:shadow-outline">
                    <option value="">-- Select Term --</option>
                    <option value="short">Short Term</option>
                    <option value="long">Long Term</option>
                </select>
            </div>
            <div class="flex items-center justify-between">
                <button type="submit"
                        class="bg-blue-500 hover:bg-blue-700 text-white font-bold py-2 px-4 rounded focus:outline-none focus:shadow-outline">
                    Reserve
                </button>
            </div>
        </form>
    </div>
</div>
</body>
</html>
