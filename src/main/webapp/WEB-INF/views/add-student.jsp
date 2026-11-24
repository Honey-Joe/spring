
<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Add Student</title>
</head>
<body>

<h2>Add New Student</h2>

<form action="${pageContext.request.contextPath}/students/save"
      method="post">

    Name:
    <input type="text" name="name" required>
    <br><br>

    Email:
    <input type="email" name="email" required>
    <br><br>

    Department:
    <input type="text" name="department" required>
    <br><br>

    <button type="submit">Save Student</button>

</form>

<br>

<a href="${pageContext.request.contextPath}/students">
    Back to Student List
</a>

</body>
</html>
