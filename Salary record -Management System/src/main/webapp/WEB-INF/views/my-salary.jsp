<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<title>My Salary</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-container">
<div class="content-card">
<h2>My Salary Records</h2>
<div class="table-wrapper">
<table>
<tr><th>Month</th><th>Basic</th><th>Allowances</th><th>Deductions</th><th>Net</th></tr>
<c:forEach var="s" items="${salaries}">
<tr><td>${s.month}</td><td>${s.basic}</td><td>${s.allowances}</td><td>${s.deductions}</td><td>${s.netSalary}</td></tr>
</c:forEach>
</table>
</div>
<c:if test="${empty salaries}"><p>No salary records found.</p></c:if>
<a class="back-link" href="${pageContext.request.contextPath}/employees/profile">Back to Profile</a>
</div>
</div>
</body>
</html>