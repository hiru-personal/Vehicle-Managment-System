<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ include file="components/navbar.jsp" %>
<!-- feedback branch -->
<div class="max-w-5xl mx-auto bg-white p-6 rounded shadow mt-5">
    <h1 class="text-2xl font-bold mb-4">Customer Feedback</h1>

    <table class="min-w-full bg-white border border-gray-200">
        <thead>
        <tr class="bg-gray-100">
            <th class="py-2 px-4 border-b">Name</th>
            <th class="py-2 px-4 border-b">Email</th>
            <th class="py-2 px-4 border-b">Rating</th>
            <th class="py-2 px-4 border-b">Message</th>
            <th class="py-2 px-4 border-b">Action</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<String[]> feedbackList = (List<String[]>) request.getAttribute("feedbackList");
            if (feedbackList != null) {
                for (String[] feedback : feedbackList) {
                    String timestamp = feedback[0]; // Assuming timestamp is passed as 5th element
        %>
        <tr class="hover:bg-gray-50">
            <td class="py-2 px-4 border-b"><%= feedback[1] %></td> <!-- Name -->
            <td class="py-2 px-4 border-b"><%= feedback[2] %></td> <!-- Email -->
            <td class="py-2 px-4 border-b"><%= feedback[3] %></td> <!-- Rating -->
            <td class="py-2 px-4 border-b"><%= feedback[4] %></td> <!-- Message -->
            <td class="py-2 px-4 border-b">
                <a href="deleteFeedback?timestamp=<%= timestamp %>&email=<%= java.net.URLEncoder.encode(feedback[2], "UTF-8") %>"
                   class="text-red-500 hover:text-red-700 font-semibold"
                   onclick="return confirm('Are you sure you want to delete this feedback?');">
                    Delete
                </a>

            </td>

        </tr>
        <%
                }
            }
        %>
        </tbody>
    </table>
</div>

<%@ include file="components/footer.jsp" %>
