<!-- slot Management -->
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%
//    List<String[]> slots = (List<String[]>) request.getAttribute("slots");
    String[][] slots = (String[][]) request.getAttribute("slots");

%>


<%@include file="components/navbar.jsp" %>

<!-- Page Title -->
<div class="container mx-auto px-4 mt-8 mb-8 flex flex-col md:flex-row md:items-center md:justify-between">
    <div>
        <h1 class="text-3xl font-bold text-gray-800 mb-2 md:mb-0">Dashboard</h1>
        <p class="text-gray-600">View and manage parking slot availability</p>
    </div>

    <div class="mt-4 md:mt-0">

        <a href="avalibleSlotes"
           class="inline-block bg-green-500 text-white px-6 py-2 rounded-lg hover:bg-green-800 transition">
            Avalible slotes
        </a>

        <a href="newEntry"
                class="inline-block bg-blue-600 text-white px-6 py-2 rounded-lg hover:bg-blue-800 transition">
            + New Entry
        </a>

    </div>
</div>




<!-- Parking Slots -->
<div class="container mx-auto px-4 grid grid-cols-2 sm:grid-cols-3 md:grid-cols-4 lg:grid-cols-6 gap-4 mb-12">


    <%
        if (slots != null) {
            for (int i = 0; i < slots.length; i++) {
                String[] slot = slots[i];
                if (slot == null) continue;
                if (!"active".equalsIgnoreCase(slot[3])) {
                    continue;
                }

                String slotId = slot[0];
                String slotType = slot[1];
                String status = slot[2];

                if ("true".equals(status)) {
                    status = "Available";
    %>
    <div class="p-4 rounded-xl shadow-lg bg-green-100 text-green-800 hover:scale-105 hover:shadow-xl transition cursor-pointer">
        <h2 class="text-lg font-semibold text-center"><%= slotId %></h2>
        <p class="text-center text-sm">Type: <%= slotType %></p>
        <p class="text-center text-sm"><%= status %></p>
    </div>
    <%
    } else {
        status = "Reserved";
    %>
    <div class="p-4 rounded-xl shadow-lg bg-red-100 text-red-800 hover:scale-105 hover:shadow-xl transition cursor-pointer">
        <h2 class="text-lg font-semibold text-center"><%= slotId %></h2>
        <p class="text-center text-sm">Type: <%= slotType %></p>
        <p class="text-center text-sm"><%= status %></p>
    </div>
    <%
            }
        }
    } else {
    %>
    <p class="col-span-full text-center text-gray-500">No slots found.</p>
    <%
        }
    %>
</div>


