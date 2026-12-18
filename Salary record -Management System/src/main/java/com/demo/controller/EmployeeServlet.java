package com.demo.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.demo.Service.*;
import com.demo.exception.*;
import com.demo.model.Employee;

@WebServlet("/employees/*")
public class EmployeeServlet extends HttpServlet {
	private final EmployeeService service = new EmployeeServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String action = req.getPathInfo();
		HttpSession session = req.getSession(false);
		try {
			if ("/profile".equals(action)) {
				req.setAttribute("employee", service.getEmployeeById((Integer) session.getAttribute("employeeId")));
				show(req, res, "profile");
			} else if (!"ADMIN".equals(session.getAttribute("role"))) {
				res.sendError(HttpServletResponse.SC_FORBIDDEN);
			} else if ("/dashboard".equals(action)) {
				req.setAttribute("totalEmployees", service.getTotalEmployees());
				show(req, res, "dashboard");
			} else if ("/list".equals(action)) {
				req.setAttribute("employees", service.getAllEmployees());
				req.setAttribute("totalEmployees", service.getTotalEmployees());
				show(req, res, "employee-list");
			} else if ("/new".equals(action)) {
				show(req, res, "employee-form");
			} else if ("/edit".equals(action)) {
				req.setAttribute("employee", service.getEmployeeById(Integer.parseInt(req.getParameter("id"))));
				show(req, res, "employee-form");
			} else {
				res.sendError(HttpServletResponse.SC_NOT_FOUND);
			}
		} catch (NumberFormatException e) {
			error(req, res, "Invalid employee ID.");
		} catch (EmployeeNotFoundException | EmployeeException e) {
			error(req, res, e.getMessage());
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
		if (!"ADMIN".equals(req.getSession(false).getAttribute("role"))) {
			res.sendError(HttpServletResponse.SC_FORBIDDEN);
			return;
		}
		String action = req.getPathInfo();
		try {
			Employee e = new Employee(req.getParameter("fullname"), req.getParameter("email"),
					req.getParameter("password"), req.getParameter("contact"));
			if ("/create".equals(action)) {
				service.register(e);
			} else if ("/update".equals(action)) {
				e.setId(Integer.parseInt(req.getParameter("id")));
				service.updateEmployee(e);
			} else if ("/delete".equals(action)) {
				service.deleteEmployee(Integer.parseInt(req.getParameter("id")));
			} else {
				res.sendError(HttpServletResponse.SC_NOT_FOUND);
				return;
			}
			res.sendRedirect(req.getContextPath() + "/employees/list");
		} catch (NumberFormatException ex) {
			error(req, res, "Invalid employee ID.");
		} catch (DuplicateEmailException | EmployeeNotFoundException | EmployeeException ex) {
			error(req, res, ex.getMessage());
		}
	}

	private void show(HttpServletRequest req, HttpServletResponse res, String view) throws ServletException, IOException {
		req.getRequestDispatcher("/WEB-INF/views/" + view + ".jsp").forward(req, res);
	}

	private void error(HttpServletRequest req, HttpServletResponse res, String message) throws ServletException, IOException {
		req.setAttribute("error", message);
		show(req, res, "error");
	}
}