<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Users List</title>
</head>
<body>
<h2>Users List</h2>
<a href="users/add">Add New User</a>
<table border="1" cellpadding="5">
    <tr>
        <th>ID</th><th>Name</th><th>Last Name</th><th>Email</th><th>Age</th><th>Actions</th>
    </tr>
    <c:forEach var="user" items="${users}">
        <tr>
            <td>${user.id}</td>
            <td>${user.name}</td>
            <td>${user.lastName}</td>
            <td>${user.email}</td>
            <td>${user.age}</td>
            <td>
                <a href="users/edit?id=${user.id}">Edit</a>
                <a href="users/delete?id=${user.id}">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
