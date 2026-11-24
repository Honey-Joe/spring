
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Student Management</title>
</head>
<body>

<h2>Student Management System</h2>

<a href="${pageContext.request.contextPath}/students/add">
    Add New Student
</a>

<br><br>

<table border="1" cellpadding="10">

    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Department</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="student" items="${students}">

        <tr>
            <td>${student.id}</td>
            <td>${student.name}</td>
            <td>${student.email}</td>
            <td>${student.department}</td>

            <td>
                <a href="${pageContext.request.contextPath}/students/edit/${student.id}">
                    Edit
                </a>

                |

                <a href="${pageContext.request.contextPath}/students/delete/${student.id}"
                   onclick="return confirm('Delete this student?')">
                    Delete
                </a>
            </td>
        </tr>

    </c:forEach>

</table>

</body>
</html>
