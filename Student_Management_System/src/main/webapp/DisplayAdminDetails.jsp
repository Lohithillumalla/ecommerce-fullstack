<%@page import="com.student.entity.AdminDetails"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center>
<h3>All Admin Details</h3>
<%List<AdminDetails> list=(List<AdminDetails>) request.getAttribute("alladmindetails"); %>
<%= list %>

<form action=""><tr>
<td>
<form action="deletedadminbyusingid">
<input value=<%=AdminDetails.getId() %> hidden="true" name="id">>
<input type="submit" value="DELETE">
</form></tr>
</center>

</body>
</html>