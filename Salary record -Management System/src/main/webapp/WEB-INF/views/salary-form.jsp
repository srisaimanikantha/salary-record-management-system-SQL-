<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<title>Add Salary</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-container">
<div class="auth-card">
<h2>Add Salary</h2>
<form action="${pageContext.request.contextPath}/salaries/create" method="post">
<label>Employee</label>
<select name="employeeId" required>
<option value="">-- Select --</option>
<c:forEach var="e" items="${employees}">
<option value="${e.id}"><c:out value="${e.fullName}"/> (ID ${e.id})</option>
</c:forEach>
</select>
<label>Month</label><input type="month" name="month" required>
<label>Basic</label><input type="number" name="basic" min="1" step="0.01" required>
<label>Allowances</label><input type="number" name="allowances" min="0" step="0.01" value="0" required>
<label>Deductions</label><input type="number" name="deductions" min="0" step="0.01" value="0" required>
<button type="submit" class="btn-primary">Save Salary</button>
</form>
<a class="back-link" href="${pageContext.request.contextPath}/salaries/list">Back</a>
</div>
</div>
</body>
</html>