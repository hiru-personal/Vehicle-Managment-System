<%--Online Booking--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%
    List<String[]> slots = (List<String[]>) request.getAttribute("reserved");
%>

<%@include file="components/navbar.jsp" %>
<!-- Page Title -->
<div class="container mx-auto px-4 mt-12 mb-6">
    <h1 class="text-3xl font-bold text-gray-800 mb-2">Reserved Parking Entries</h1>
    <p class="text-gray-600">List of currently reserved parking slots and vehicle info</p>

<a href="newEntry"
   class="inline-block bg-green-600 text-white px-6 py-2 mt-3 rounded-lg hover:bg-gray-700 transition">
    + New Entry
</a>
</div>
<!-- Table -->
<div class="container mx-auto px-4">
    <div class="overflow-x-auto rounded-lg shadow">
        <table class="min-w-full bg-white border border-gray-200 text-sm text-gray-800">
            <thead class="bg-gray-100 text-gray-700 uppercase text-xs">
            <tr>
                <th class="py-3 px-4 text-left">Name</th>
                <th class="py-3 px-4 text-left">Mobile</th>
                <th class="py-3 px-4 text-left">Vehicle No</th>
                <th class="py-3 px-4 text-left">Entry Date</th>
                <th class="py-3 px-4 text-left">Slot</th>
                <th class="py-3 px-4 text-left">Term</th>
                <th class="py-3 px-4 text-left">Exit Date</th>
                <th class="py-3 px-4 text-left">Actions</th>
            </tr>
            </thead>
            <tbody class="divide-y divide-gray-100">
            <% if (slots != null && !slots.isEmpty()) {
                for (String[] entry : slots) {
                    String name = entry[0];
                    String mobile = entry[1];
                    String vehicleNo = entry[2];
                    String entryDate = entry[3];
                    String slotNo = entry[4];
                    String term = entry[5];
                    String exitDate = (entry.length > 6 && entry[6] != null && !entry[6].isEmpty()) ? entry[6] : "N/A";
            %>
            <tr class="hover:bg-gray-50 transition">
                <td class="py-3 px-4"><%= name %></td>
                <td class="py-3 px-4"><%= mobile %></td>
                <td class="py-3 px-4"><%= vehicleNo %></td>
                <td class="py-3 px-4"><%= entryDate %></td>
                <td class="py-3 px-4"><%= slotNo %></td>
                <td class="py-3 px-4"><%= term %></td>
                <td class="py-3 px-4"><%= exitDate %></td>
                <td class="py-3 px-4 flex gap-2">
                    <!-- Edit Button -->
                    <a href="editReserve?vehicleNo=<%= vehicleNo %>" class="text-blue-600 hover:text-blue-800" title="Edit">
                        <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" fill="none"
                             viewBox="0 0 24 24" stroke="currentColor">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11 5H6a2 2 0 00-2 2v11a2 2 0 002 2h11a2 2 0 002-2v-5M18.5 2.5a2.121 2.121 0 113 3L12 15l-4 1 1-4 9.5-9.5z"></path>
                        </svg>
                    </a>
                    <!-- Delete Button -->
                    <a href="deleteEntry?vehicleNo=<%= vehicleNo %>" class="text-red-600 hover:text-red-800" title="Delete" onclick="return confirm('Delete this entry?')">
                        <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" fill="none"
                             viewBox="0 0 24 24" stroke="currentColor">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2"
                                  d="M6 18L18 6M6 6l12 12"></path>
                        </svg>
                    </a>
                </td>
            </tr>
            <% } } else { %>
            <tr>
                <td colspan="8" class="text-center py-4 text-gray-500">No reserved entries found.</td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </div>
</div>


<%@include file="components/footer.jsp" %>
