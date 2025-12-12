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
	<h1>Cricket</h1>
	<a href="addPlayerForm" class="btn btn-primary">Add Player</a>
	<table class="table  table-dark table-hover"border="1" cellpadding="10">
		<thead>

			<tr>
				<th>Player Jno.</th>
				<th>Player Name</th>
				<th>Player Matches</th>
				<th>Delete</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="player" items="${players }">
				<tr>
				<td>${player.jno}</td>
				<td>${player.name}</td>
				<td>${player.match}</td>
				<td><a href="deletePlayer/${player.jno }" class="btn btn-danger" onclick="return confirm('Are you sure you want to delete this record?');">Delete</a></td>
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