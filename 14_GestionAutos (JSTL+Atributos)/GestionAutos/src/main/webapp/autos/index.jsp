<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<h1>Indicc</h1>

	Tu auto es el: ${patentin}

	<h3>Listado:</h3>
	<table border="2">
		<thead>
			<th>Patente</th>
			<th>Velocidad</th>
		</thead>
		<tbody>
			<c:forEach var="auto" items="${autitos}">
				<tr>
					<td>${auto.patente}</td>
					<td>${auto.velocidad}</td>
				</tr>
			</c:forEach>
		</tbody>
	</table>


	<h1>Alta</h1>
	<form action="AutosController" method="Post">

		<input name="accion" value="alta" /><br> <input name="patente"
			value="" /><br> <input type="submit" value="Listo!" />

	</form>



</body>
</html>