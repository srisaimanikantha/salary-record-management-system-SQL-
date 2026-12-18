<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<title>Register</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-container">
<div class="auth-card">
<h2>Create Account</h2>
<c:if test="${not empty error}"><div class="error"><c:out value="${error}"/></div></c:if>
<form action="${pageContext.request.contextPath}/register" method="post">
<label>Full Name</label><input type="text" name="fullname" minlength="3" maxlength="50" required>
<label>Email</label><input type="email" name="email" maxlength="50" required>
<label>Password</label><input type="password" name="password" minlength="8" required>
<label>Contact</label><input type="tel" name="contact" pattern="[6-9][0-9]{9}" required>
<button type="submit" class="btn-primary">Register</button>
</form>
<p class="auth-footer"><a href="${pageContext.request.contextPath}/login.jsp">Login</a></p>
</div>
</div>
</body>
</html>