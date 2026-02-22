

<%--User management--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ include file="components/navbar.jsp" %>

<div class="max-w-5xl mx-auto bg-white p-6 rounded shadow mt-5">
    <h1 class="text-2xl font-bold mb-4">Manage Users</h1>

    <!-- Add User Form -->
    <form action="manageUsers" method="post" class="space-y-4">
        <input type="hidden" name="action" value="add">
        <div>
            <label for="name" class="block text-sm font-medium text-gray-700">Name</label>
            <input type="text" id="name" name="name" required class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500" />
        </div>

        <div>
            <label for="password" class="block text-sm font-medium text-gray-700">Password</label>
            <input type="password" id="password" name="password" required class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500" />
        </div>

        <button type="submit" class="bg-green-600 text-white px-6 py-2 rounded-lg hover:bg-green-700 transition">
            Add User
        </button>
    </form>

    <!-- Delete User Form -->
    <form action="manageUsers" method="post" onsubmit="return confirm('Are you sure you want to delete this user?');" class="space-y-4 mt-5">
        <input type="hidden" name="action" value="delete">
        <div>
            <label for="deleteName" class="block text-sm font-medium text-gray-700">User Name</label>
            <input type="text" id="deleteName" name="name" required class="mt-1 block w-full border border-gray-300 rounded-lg px-4 py-2 focus:ring-blue-500 focus:border-blue-500" />
        </div>

        <button type="submit" class="bg-red-600 text-white px-6 py-2 rounded-lg hover:bg-red-700 transition">
            Delete User
        </button>
    </form>

    <!-- Users List (Display All Users) -->
    <h2 class="text-xl font-semibold mt-8 mb-4">All Users</h2>
    <table class="min-w-full bg-white border border-gray-200">
        <thead>
        <tr class="bg-gray-100">
            <th class="py-2 px-4 border-b">Name</th>
            <th class="py-2 px-4 border-b">Password</th>
            <th class="py-2 px-4 border-b">Actions</th>
        </tr>
        </thead>
        <tbody>
        <%
            // Retrieve the users from the request attribute
            List<String[]> users = (List<String[]>) request.getAttribute("users");
            if (users != null) {
                for (String[] user : users) {
        %>
        <tr class="hover:bg-gray-50">
            <td class="py-2 px-4 border-b"><%= user[0] %></td> <!-- Name -->
            <td class="py-2 px-4 border-b"><%= user[1] %></td> <!-- Password -->
            <td class="py-2 px-4 border-b">
                <form action="manageUsers" method="post" onsubmit="return confirm('Are you sure you want to delete this user?');">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="name" value="<%= user[0] %>">
                    <button type="submit" class="bg-red-500 hover:bg-red-600 text-white px-3 py-1 rounded text-sm">Delete</button>
                </form>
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
