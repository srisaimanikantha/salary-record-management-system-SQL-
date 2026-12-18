<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<title>Employee Form</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-container">
<div class="auth-card">
<h2>${empty employee ? 'Add Employee' : 'Edit Employee'}</h2>
<form action="${pageContext.request.contextPath}/employees/${empty employee ? 'create' : 'update'}" method="post">
<input type="hidden" name="id" value="${employee.id}">
<label>Full Name</label><input type="text" name="fullname" value="<c:out value='${employee.fullName}'/>" minlength="3" required>
<label>Email</label><input type="email" name="email" value="<c:out value='${employee.email}'/>" required>
<c:if test="${empty employee}">
<label>Temporary Password</label><input type="password" name="password" minlength="8" required>
</c:if>
<label>Contact</label><input type="tel" name="contact" value="<c:out value='${employee.contact}'/>" pattern="[6-9][0-9]{9}" required>
<button type="submit" class="btn-primary">Save</button>
</form>
<a class="back-link" href="${pageContext.request.contextPath}/employees/list">Back</a>
</div>
</div>
</body>
</html>