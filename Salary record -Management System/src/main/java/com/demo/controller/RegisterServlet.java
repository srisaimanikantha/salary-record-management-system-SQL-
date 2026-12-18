package com.demo.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.demo.Service.*;
import com.demo.exception.*;
import com.demo.model.Employee;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	private final EmployeeService service = new EmployeeServiceImpl();

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
		Employee e = new Employee(req.getParameter("fullname"), req.getParameter("email"),
				req.getParameter("password"), req.getParameter("contact"));
		try {
			service.register(e);
			res.sendRedirect(req.getContextPath() + "/login.jsp?registered=1");
		} catch (DuplicateEmailException | EmployeeException ex) {
			getServletContext().log("Registration failed", ex);
			req.setAttribute("error", ex.getMessage());
			req.getRequestDispatcher("/register.jsp").forward(req, res);
		}
	}
}
