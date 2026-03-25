<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h3>Update Admin Details</h3>
<form action="updateadmindetails">
<input value=<%=AdminDetails.getAdminemailid() %> name="adminemailid">
<br>
<input value=<%=AdminDetails.getPassword() %> name="password">
<br>
<input value=<%=AdminDetails.getRole() %> name="role">
<br>
<input type="submit">
</form>
</body>
</html>