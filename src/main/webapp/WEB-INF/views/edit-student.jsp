
<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Edit Student</title>
</head>
<body>

<h2>Edit Student</h2>

<form action="${pageContext.request.contextPath}/students/update"
      method="post">

    <input type="hidden" name="id" value="${student.id}">

    Name:
    <input type="text"
           name="name"
           value="${student.name}"
           required>
    <br><br>

    Email:
    <input type="email"
           name="email"
           value="${student.email}"
           required>
    <br><br>

    Department:
    <input type="text"
           name="department"
           value="${student.department}"
           required>
    <br><br>

    <button type="submit">Update Student</button>

</form>

</body>
</html>
