<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2 style='color:red;background-color:blue;text-align:center'>Home page...${message}</h2>

<table width="100%" border="2" bgcolor="#123456">

<tr>
<th>Username</th>
<th>Password</th>
</tr>

<tr align="center">
<td>${user.username}</td>
<td>${user.password}</td>
</tr>

</table>
</body>
</html>