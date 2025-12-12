<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h1>Add Student</h1>
	<form:form action="addStudent" method="post" modelAttribute="addStudent">
Enter Roll_No. <form:input path="rno" />
		<br>
Enter Name <form:input path="sname" />
		<br>

Enter Course <form:input path="course" />
		<br>
Enter Percentage <form:input path="per" />
		<br>
		<input type="submit" name="s1" value="addStudent" />
	</form:form>

</body>
</html>