<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add User</title>
</head>
<body>
<h2>Add New User</h2>
<form action="add" method="post">
    Name: <input type="text" name="name"/><br/>
    Last Name: <input type="text" name="lastName"/><br/>
    Email: <input type="text" name="email"/><br/>
    Age: <input type="number" name="age"/><br/>
    <input type="submit" value="Add"/>
</form>
<a href="../users">Back to List</a>
</body>
</html>
