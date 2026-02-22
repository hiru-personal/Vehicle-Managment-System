<%--Online Booking--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>

<%@ include file="components/navbar.jsp"%>

<div class="max-w-5xl mx-auto bg-white p-6 rounded shadow mt-5">
  <h1 class="text-2xl font-bold mb-4">Reservation List</h1>

  <table class="min-w-full bg-white border border-gray-200">
    <thead>
    <tr class="bg-gray-100">
      <th class="py-2 px-4 border-b">Name</th>
      <th class="py-2 px-4 border-b">Mobile</th>
      <th class="py-2 px-4 border-b">Vehicle No</th>
      <th class="py-2 px-4 border-b">DateTime</th>
      <th class="py-2 px-4 border-b">Type</th>
      <th class="py-2 px-4 border-b">Term</th>
      <th class="py-2 px-4 border-b">Actions</th>
    </tr>
    </thead>
    <tbody>
    <%
      List<String[]> reservations = (List<String[]>) request.getAttribute("reservations");
      if (reservations != null) {
        for (String[] r : reservations) {
    %>
    <tr class="hover:bg-gray-50">
      <td class="py-2 px-4 border-b"><%= r[0] %></td>
      <td class="py-2 px-4 border-b"><%= r[1] %></td>
      <td class="py-2 px-4 border-b"><%= r[2] %></td>
      <td class="py-2 px-4 border-b"><%= r[3] %></td>
      <td class="py-2 px-4 border-b"><%= r[4] %></td>
      <td class="py-2 px-4 border-b"><%= r[5] %></td>
      <td class="py-2 px-4 border-b">
        <div class="flex space-x-2">
          <!-- Edit Button -->
          <form action="editReservation" method="get">
            <input type="hidden" name="vehicleNo" value="<%= r[2] %>">
            <button type="submit" class="bg-blue-500 hover:bg-blue-600 text-white px-3 py-1 rounded text-sm">Edit</button>
          </form>
          <!-- Delete Button -->
          <form action="deleteReservation" method="post" onsubmit="return confirm('Are you sure you want to delete this reservation?');">
            <input type="hidden" name="vehicleNo" value="<%= r[2] %>">
            <button type="submit" class="bg-red-500 hover:bg-red-600 text-white px-3 py-1 rounded text-sm">Delete</button>
          </form>
        </div>
      </td>

    </tr>
    <%
        }
      }
    %>
    </tbody>
  </table>
</div>

<%@ include file="components/footer.jsp"%>
