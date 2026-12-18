
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard | Employee Portal</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="layout">

    <aside class="sidebar">

        <h2>Employee Portal</h2>

        <a href="${pageContext.request.contextPath}/employees/dashboard">
            Dashboard
        </a>

        <a href="${pageContext.request.contextPath}/employees/list">
            Employees
        </a>

        <a href="${pageContext.request.contextPath}/salaries/list">
            Salaries
        </a>

        <form action="${pageContext.request.contextPath}/logout"
              method="post">
            <button type="submit">Logout</button>
        </form>

    </aside>

    <main class="main-content">

        <header class="topbar">
            <h2>Dashboard</h2>

            <span>
                Welcome,
                <c:out value="${sessionScope.fullname}" />
            </span>
        </header>

        <div class="stats-grid">

            <div class="stat-card">
                <h3>Total Employees</h3>
                <h1>
                    <c:out value="${totalEmployees}" />
                </h1>
            </div>

        </div>

        <div class="content-card">

            <a class="btn-primary"
               href="${pageContext.request.contextPath}/employees/new">
                + Add Employee
            </a>

            <a class="btn-secondary"
               href="${pageContext.request.contextPath}/salaries/new">
                + Add Salary
            </a>

        </div>

    </main>

</div>

</body>
</html>
