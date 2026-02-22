
<%--Online Booking--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<%
  String[] reservation = (String[]) request.getAttribute("reservation");
%>
<%@ include file="components/navbar.jsp"%>

<div class="max-w-5xl mx-auto bg-white p-6 rounded shadow mt-5">
  <h1 class="text-2xl font-bold mb-4">Edit Reservation</h1>
  <form action="updateReservation" method="post" class="space-y-4">
    <input type="hidden" name="oldVehicleNo" value="<%= reservation[2] %>">
    <!-- Name -->
    <div>
      <label for="name" class="block text-sm font-medium text-gray-700">Name</label>
      <input type="text" id="name" name="name" value="<%= reservation[0] %>" required
             class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500" />
    </div>

    <!-- Mobile -->
    <div>
      <label for="mobile" class="block text-sm font-medium text-gray-700">Mobile</label>
      <input type="text" id="mobile" name="mobile" value="<%= reservation[1] %>" required
             class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500" />
    </div>

    <!-- Vehicle No -->
    <div>
      <label for="vehicleNo" class="block text-sm font-medium text-gray-700">Vehicle Number</label>
      <input type="text" id="vehicleNo" name="vehicleNo" value="<%= reservation[2] %>" required
             class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500" />
    </div>

    <!-- DateTime -->
    <div>
      <label for="entryTime" class="block text-sm font-medium text-gray-700">Date and Time</label>
      <input type="datetime-local" id="entryTime" name="entryTime" value="<%= reservation[3] %>" required
             class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500" />
    </div>

    <!-- Type -->
    <div>
      <label for="type" class="block text-sm font-medium text-gray-700">Type</label>
      <select id="type" name="type" required
              class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500">
        <option value="standard" <%= "standard".equals(reservation[4]) ? "selected" : "" %>>Standard</option>
        <option value="premium" <%= "premium".equals(reservation[4]) ? "selected" : "" %>>Premium</option>
      </select>
    </div>

    <!-- Term -->
    <div>
      <label for="term" class="block text-sm font-medium text-gray-700">Term</label>
      <select id="term" name="term" required
              class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500">
        <option value="long" <%= "long".equals(reservation[5]) ? "selected" : "" %>>Long Term</option>
        <option value="short" <%= "short".equals(reservation[5]) ? "selected" : "" %>>Short Term</option>
      </select>
    </div>

    <!-- Submit -->
    <div class="flex justify-end">
      <button type="submit" class="bg-blue-500 hover:bg-blue-600 text-white px-6 py-2 rounded-lg">
        Update Reservation
      </button>
    </div>
  </form>


</div>

<%@ include file="components/footer.jsp"%>
