<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous">
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<a href="addStudentForm" class="btn btn-primary">Add Student</a>
	<table class="table table-responsive " cellpadding="1" border="0">
		<thead>
			<tr>
				<th>Student Roll No</th>
				<th>Student Name</th>
				<th>Student Course</th>
				<th>Student Result</th>
				<th>Delete</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="student" items="${students}">
				<tr>
					<td>${student.rno}</td>
					<td>${student.sname}</td>
					<td>${student.course}</td>
					<td>${student.per}</td>
					<td><a href="/deleteStudent/${student.rno}" class="btn btn-danger" onclick="return confirm('Are you sure you want to delete this record?');">>Delete</a></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>


	<script
			src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"
			integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI"
			crossorigin="anonymous"></script>
</body>
</html>