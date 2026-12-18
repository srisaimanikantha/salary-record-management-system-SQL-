<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<title>Salaries</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="layout">
<aside class="sidebar">
<h2>Employee Portal</h2>
<a href="${pageContext.request.contextPath}/employees/dashboard">Dashboard</a>
<a href="${pageContext.request.contextPath}/employees/list">Employees</a>
<a href="${pageContext.request.contextPath}/salaries/list">Salaries</a>
<form action="${pageContext.request.contextPath}/logout" method="post"><button type="submit">Logout</button></form>
</aside>
<main class="main-content">
<div class="content-card">
<div class="table-header">
<h2>Salary Records</h2>
<a class="btn-primary" href="${pageContext.request.contextPath}/salaries/new">+ Add Salary</a>
</div>
<div class="table-wrapper">
<table>
<tr><th>Month</th><th>Employee</th><th>Basic</th><th>Allowances</th><th>Deductions</th><th>Net</th><th>Action</th></tr>
<c:forEach var="s" items="${salaries}">
<tr>
<td>${s.month}</td>
<td><c:out value="${s.employeeName}"/></td>
<td>${s.basic}</td><td>${s.allowances}</td><td>${s.deductions}</td><td>${s.netSalary}</td>
<td>
<form action="${pageContext.request.contextPath}/salaries/delete" method="post" class="inline-form" onsubmit="return confirm('Delete this record?');">
<input type="hidden" name="id" value="${s.id}">
<button type="submit" class="delete-btn">Delete</button>
</form>
</td>
</tr>
</c:forEach>
</table>
</div>
<c:if test="${empty salaries}"><p>No salary records found.</p></c:if>
</div>
</main>
</div>
</body>
</html>
