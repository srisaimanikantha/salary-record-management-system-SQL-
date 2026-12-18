<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<title>Employees</title>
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
<h2>All Employees (${totalEmployees})</h2>
<a class="btn-primary" href="${pageContext.request.contextPath}/employees/new">+ Add Employee</a>
</div>
<div class="table-wrapper">
<table>
<tr><th>ID</th><th>Name</th><th>Email</th><th>Contact</th><th>Actions</th></tr>
<c:forEach var="e" items="${employees}">
<tr>
<td>${e.id}</td>
<td><c:out value="${e.fullName}"/></td>
<td><c:out value="${e.email}"/></td>
<td><c:out value="${e.contact}"/></td>
<td class="actions">
<a class="edit-link" href="${pageContext.request.contextPath}/employees/edit?id=${e.id}">Edit</a>
<form action="${pageContext.request.contextPath}/employees/delete" method="post" class="inline-form" onsubmit="return confirm('Delete this employee?');">
<input type="hidden" name="id" value="${e.id}">
<button type="submit" class="delete-btn">Delete</button>
</form>
</td>
</tr>
</c:forEach>
</table>
</div>
<c:if test="${empty employees}"><p>No employees found.</p></c:if>
</div>
</main>
</div>
</body>
</html>