<%--Entry and Exit management--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%
    List<String[]> slots = (List<String[]>) request.getAttribute("slots");
    String selectedSlot = (String) request.getAttribute("slot");

%>

<%@include file="components/navbar.jsp" %>

<div class="min-h-screen flex items-center justify-center">
    <div class="bg-white p-6 rounded-lg shadow-lg space-y-4 max-w-xl w-full">
        <h2 class="text-2xl font-bold mb-6 text-gray-800">Parking Reservation Form</h2>

        <form id="reservationForm" action="editReserve" method="post" class="bg-white p-6 rounded-lg space-y-4 max-w-xl">

            <!-- Name -->
            <!-- Name -->
            <div>
                <input type="hidden" name="oldId" value="<%= request.getAttribute("vehicleNo") %>">
                <label for="name" class="block text-sm font-medium text-gray-700">Name</label>
                <input type="text" id="name" name="name" required
                       value="<%= request.getAttribute("name") != null ? request.getAttribute("name") : "" %>"
                       class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500" />
            </div>

            <!-- Mobile -->
            <div>
                <label for="mobile" class="block text-sm font-medium text-gray-700">Mobile</label>
                <input type="text" id="mobile" name="mobile" required
                       value="<%= request.getAttribute("mobile") != null ? request.getAttribute("mobile") : "" %>"
                       class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500"
                       placeholder="e.g. 9876543210" />
            </div>

            <!-- Vehicle No -->
            <div>
                <label for="vehicleNo" class="block text-sm font-medium text-gray-700">Vehicle Number</label>
                <input type="text" id="vehicleNo" name="vehicleNo" required
                       value="<%= request.getAttribute("vehicleNo") != null ? request.getAttribute("vehicleNo") : "" %>"
                       class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500"
                       placeholder="e.g. KA01AB1234" />
            </div>

            <!-- Entry Date & Time -->
            <div>
                <label for="entryTime" class="block text-sm font-medium text-gray-700">Entry Date & Time</label>
                <input type="datetime-local" id="entryTime" name="entryTime" required
                       value="<%= request.getAttribute("entryTime") != null ? request.getAttribute("entryTime") : "" %>"
                       class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500" />
            </div>

            <!-- Slot Selection -->
            <div>
                <label for="slot" class="block text-sm font-medium text-gray-700">Select Slot</label>
                <select id="slot" name="slot" required
                        class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500">

                    <%

                        if (slots != null) {
                            for (String[] slot : slots) {
                                String slotId = slot[0];
                                String slotName = slot[1];
                                String selected = slotId.equals(selectedSlot) ? "selected" : "";
                    %>
                    <option value="<%= slotId %>" <%= selected %>><%= slotId %> - <%= slotName %></option>
                    <%
                            }
                        }
                    %>
                </select>
            </div>

            <!-- Term Selection -->
            <div>
                <label for="term" class="block text-sm font-medium text-gray-700">Select Term</label>
                <select id="term" name="term" required
                        class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500">
                    <%
                        String selectedTerm = (String) request.getAttribute("term");
                    %>
                    <option value="Short Term" <%= "Short Term".equals(selectedTerm) ? "selected" : "" %>>Short Term</option>
                    <option value="Long Term" <%= "Long Term".equals(selectedTerm) ? "selected" : "" %>>Long Term</option>
                </select>
            </div>

            <div>
                <label for="entryTime" class="block text-sm font-medium text-gray-700">Exit Date & Time</label>
                <input type="datetime-local" id="exitTime" name="exitTime"
                       value="<%= request.getAttribute("exitTime") != null ? request.getAttribute("exitTime") : "" %>"
                       class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500" />
            </div>


            <!-- Submit Button -->
            <div class="flex justify-end">
                <button type="submit"
                        class="bg-blue-600 text-white px-6 py-2 rounded-lg hover:bg-blue-700 transition">
                    Update
                </button>
            </div>
        </form>
    </div>
</div>


<%@include file="components/footer.jsp" %>

