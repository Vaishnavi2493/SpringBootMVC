<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2 style='color:blue;background-color: pink;text-align: center'>${message}</h2>

<table width="100%" border="2" text-align="center" bgcolor="#123456">
<tr>
<th>ID</th>
<th>Name</th>
<th>Standard</th>
<th>Marks</th>
</tr>

<tr align="center">
<td>${student.id}</td>
<td>${student.name}</td>
<td>${student.std}</td>
<td>${student.marks}</td>




</table>
</body>
</html>