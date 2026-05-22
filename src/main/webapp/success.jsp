<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login success</title>
</head>
<body>
<%String name=(String)session.getAttribute("name"); %>
<h1>Hey <%=name%> Login success</h1>
</body>
</html>