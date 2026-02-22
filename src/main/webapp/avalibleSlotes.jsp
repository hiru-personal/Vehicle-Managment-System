<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@include file="components/navbar.jsp" %>
<!-- slot Management -->
<body class="bg-gray-100">

<div class="max-w-6xl mx-auto p-6">
    <h1 class="text-3xl font-bold text-center mb-6">Available Slots</h1>

    <div class="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
        <%
            List<Integer> slots = (List<Integer>) request.getAttribute("slots");
            if (slots != null && !slots.isEmpty()) {
                for (Integer id : slots) {
        %>
        <div class="bg-white shadow-lg rounded-lg p-4 flex flex-col items-center hover:shadow-xl transition">
            <div class="text-2xl font-semibold text-gray-800">Slot ID</div>
            <div class="text-4xl font-bold text-blue-600"><%= id %></div>
            <div class="mt-2 text-green-600 font-medium">Available</div>
        </div>
        <%
            }
        } else {
        %>
        <div class="col-span-full text-center text-gray-500">
            No slots are available.
        </div>
        <%
            }
        %>
    </div>
</div>

<%@include file="components/footer.jsp" %>
