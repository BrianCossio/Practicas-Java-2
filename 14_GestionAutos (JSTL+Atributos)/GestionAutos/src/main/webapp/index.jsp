<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h1>Indice de autos!!!</h1>

<%
request.setAttribute("nombre", "Gabriel");
response.getWriter().append("Holaaaa!!!!!");

int suma = 3+4; 
%>

Hola ${nombre}

Suma de 3 + 4: <%=suma %>

</body>
</html>