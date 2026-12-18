package com.demo.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.demo.Service.*;
import com.demo.exception.*;
import com.demo.model.Employee;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private final EmployeeService service = new EmployeeServiceImpl();

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
		try {
			Employee e = service.login(req.getParameter("email"), req.getParameter("password"));
			HttpSession old = req.getSession(false);
			if (old != null) old.invalidate();

			HttpSession session = req.getSession(true);
			session.setAttribute("employeeId", e.getId());
			session.setAttribute("fullname", e.getFullName());
			session.setAttribute("email", e.getEmail());
			session.setAttribute("role", e.getRole());
			session.setMaxInactiveInterval(20 * 60);

			String page = "ADMIN".equals(e.getRole()) ? "/employees/dashboard" : "/employees/profile";
			res.sendRedirect(req.getContextPath() + page);
		} catch (InvalidCredentialException | EmployeeException ex) {
			getServletContext().log("Login failed", ex);
			req.setAttribute("error", ex.getMessage());
			req.getRequestDispatcher("/login.jsp").forward(req, res);
		}
	}
}