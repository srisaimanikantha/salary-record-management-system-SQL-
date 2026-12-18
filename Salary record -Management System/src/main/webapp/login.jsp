
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>

    <title>Employee Login</title>

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

    <div class="auth-container">

        <div class="auth-card">

            <h2>Employee Login</h2>

            <!-- Registration Success Message -->
            <c:if test="${param.registered == '1'}">
                <div class="success">
                    Registration successful!
                    Please login to continue.
                </div>
            </c:if>

            <!-- Error Message -->
            <c:if test="${not empty error}">
                <div class="error">
                    <c:out value="${error}" />
                </div>
            </c:if>

            <!-- Login Form -->
            <form action="${pageContext.request.contextPath}/login"
                  method="post">

                <label for="email">Email Address</label>

                <input type="email"
                       id="email"
                       name="email"
                       placeholder="Enter your email"
                       required>

                <label for="password">Password</label>

                <input type="password"
                       id="password"
                       name="password"
                       placeholder="Enter your password"
                       required>

                <button type="submit" class="btn-primary">
                    Login
                </button>

            </form>

            <!-- Register Link -->
            <p class="auth-footer">
                Don't have an account?
                <a href="${pageContext.request.contextPath}/register.jsp">
                    Register Here
                </a>
            </p>

        </div>

    </div>

</body>
</html>
