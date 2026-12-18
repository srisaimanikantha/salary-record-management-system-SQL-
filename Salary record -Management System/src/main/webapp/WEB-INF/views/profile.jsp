<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<title>My Profile</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-container">
<div class="auth-card">
<h2>My Profile</h2>
<div class="profile-info">
<p><strong>ID:</strong> ${employee.id}</p>
<p><strong>Name:</strong> <c:out value="${employee.fullName}"/></p>
<p><strong>Email:</strong> <c:out value="${employee.email}"/></p>
<p><strong>Contact:</strong> <c:out value="${employee.contact}"/></p>
</div>
<a class="btn-primary" href="${pageContext.request.contextPath}/salaries/my">My Salary Records</a>
<form action="${pageContext.request.contextPath}/logout" method="post"><button type="submit">Logout</button></form>
</div>
</div>
</body>
</html>