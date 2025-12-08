<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Edit User</title>
</head>
<body>
<h2>Edit User</h2>
<form action="edit" method="post">
    <input type="hidden" name="id" value="${user.id}"/>
    Name: <input type="text" name="name" value="${user.name}"/><br/>
    Last Name: <input type="text" name="lastName" value="${user.lastName}"/><br/>
    Email: <input type="text" name="email" value="${user.email}"/><br/>
    Age: <input type="number" name="age" value="${user.age}"/><br/>
    <input type="submit" value="Update"/>
</form>
<a href="../users">Back to List</a>
</body>
</html>
