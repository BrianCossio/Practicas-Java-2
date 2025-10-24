<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="HomeController" method="get">

<h1> Get </h1>
	<input type="text" name="apellido" />
	<input type="submit"/>
</form>
<br/>
<br/>
<h1> Post </h1>
<form action="HomeController" method="post">
	<input type="text" name="apellido" />
	<input type="submit"/>
</form>


</body>
</html>