<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!-- slot Management -->
<%
    String[][] slots = (String[][]) request.getAttribute("slots");
%>

<%@include file="components/navbar.jsp"%>

<div class="container mx-auto px-4 py-8">
    <h1 class="text-3xl font-bold text-gray-800 mb-6">Slot Management</h1>

    <a href="dashboard"
       class="inline-block bg-red-600 text-white px-6 py-2 rounded-lg hover:bg-gray-700 transition">
        Back
    </a>

    <button onclick="openModal()"
            class="inline-block bg-green-600 text-white px-6 py-2 rounded-lg hover:bg-blue-700 transition">
        + New Slot
    </button>

    <div class="overflow-x-auto bg-white rounded-lg shadow mt-6">
        <table class="min-w-full divide-y divide-gray-200">
            <thead class="bg-gray-100">
            <tr>
                <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Slot ID</th>
                <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Type</th>
                <th class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Status</th>
            </tr>
            </thead>
            <tbody class="bg-white divide-y divide-gray-200">
            <% if (slots != null && slots.length > 0) {
                for (int i = 0; i < slots.length; i++) {
                    String[] slot = slots[i];
                    if (slot == null) continue;  // skip empty stack cells
                    String statusText = "active".equals(slot[3]) ? "Active" : "Inactive";
            %>
            <tr>
                <td class="px-6 py-4 whitespace-nowrap"><%= slot[0] %></td>
                <td class="px-6 py-4 whitespace-nowrap"><%= slot[1] %></td>
                <td class="px-6 py-4 whitespace-nowrap">
                    <form action="toggleSlotStatus" method="post">
                        <input type="hidden" name="slotId" value="<%= slot[0] %>">
                        <button type="submit"
                                class="px-3 py-1 inline-flex text-sm leading-5 font-semibold rounded-full
                                <%= "active".equals(slot[3]) ? "bg-green-100 text-green-800" : "bg-red-100 text-red-800" %>">
                            <%= statusText %>
                        </button>
                    </form>
                </td>
            </tr>
            <%   }
            } else { %>
            <tr>
                <td colspan="3" class="px-6 py-4 text-center text-gray-500">No slots found.</td>
            </tr>
            <% } %>
            </tbody>
        </table>
    </div>

    <!-- Modal -->
    <div id="modal" class="fixed inset-0 z-50 flex items-center justify-center bg-black bg-opacity-50 hidden">
        <div class="bg-white rounded-lg shadow-lg w-full max-w-md p-6 relative">
            <!-- Close Button -->
            <button onclick="closeModal()" class="absolute top-2 right-3 text-gray-500 hover:text-black text-2xl">&times;</button>

            <h2 class="text-2xl font-bold mb-4 text-gray-800">Add New Slot</h2>

            <form id="slotForm" class="space-y-4" action="newSlot" method="get">
                <div>
                    <label for="slotId" class="block text-sm font-medium text-gray-700">Slot ID</label>
                    <input type="number" id="slotId" name="slotId" required
                           class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500" />
                </div>

                <div>
                    <label for="slotType" class="block text-sm font-medium text-gray-700">Type</label>
                    <select id="slotType" name="slotType"
                            class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500">
                        <option value="Standard">Standard</option>
                        <option value="Premium">Premium</option>
                    </select>
                </div>

                <div class="flex justify-end">
                    <button type="button" onclick="closeModal()" class="px-4 py-2 mr-2 rounded border text-gray-600 hover:bg-gray-100">Cancel</button>
                    <button type="submit" class="bg-blue-600 text-white px-6 py-2 rounded-lg hover:bg-blue-700">Save</button>
                </div>
            </form>
        </div>
    </div>

    <!-- JS -->
    <script>
        function openModal() {
            document.getElementById('modal').classList.remove('hidden');
        }
        function closeModal() {
            document.getElementById('modal').classList.add('hidden');
        }
    </script>

    <%@include file="components/footer.jsp"%>
</div>
