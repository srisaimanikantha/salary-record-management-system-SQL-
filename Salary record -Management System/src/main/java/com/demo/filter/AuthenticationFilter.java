
package com.demo.filter;

import java.io.IOException;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;

@WebFilter({"/employees/*", "/salaries/*"})
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);

        // Check whether user is logged in
        if (session == null ||
            session.getAttribute("employeeId") == null) {

            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // Get logged-in user's role
        String role = (String) session.getAttribute("role");

        String path = req.getPathInfo();

        // Restrict salary creation and deletion to Admin
        if (path != null &&
            (path.equals("/new") ||
             path.equals("/create") ||
             path.startsWith("/delete"))) {

            if (!"ADMIN".equalsIgnoreCase(role)) {
                res.sendError(HttpServletResponse.SC_FORBIDDEN,
                        "Access Denied: Admin permission required.");
                return;
            }
        }

        // Allow request to continue
        chain.doFilter(request, response);
    }
}
