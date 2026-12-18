
package com.demo.controller;

import java.io.IOException;
import java.math.BigDecimal;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.Service.EmployeeService;
import com.demo.Service.EmployeeServiceImpl;
import com.demo.Service.SalaryService;
import com.demo.Service.SalaryServiceImpl;
import com.demo.exception.DuplicateSalaryException;
import com.demo.exception.EmployeeException;
import com.demo.model.Salary;

@WebServlet("/salaries/*")
public class SalaryServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final SalaryService salaryService = new SalaryServiceImpl();
    private final EmployeeService employeeService = new EmployeeServiceImpl();

    // GET REQUEST
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null ||
            session.getAttribute("employeeId") == null) {

            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String action = req.getPathInfo();
        String role = String.valueOf(session.getAttribute("role"));

        try {

            // Employee: View own salary
            if ("/my".equals(action)) {

                Integer id = (Integer) session.getAttribute("employeeId");

                req.setAttribute("salaries", salaryService.find(id));

                show(req, res, "my-salary");

            }

            // Admin: View all salaries
            else if ("/list".equals(action)) {

                if (!"ADMIN".equalsIgnoreCase(role)) {
                    res.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }

                req.setAttribute("salaries", salaryService.find(null));

                show(req, res, "salary-list");

            }

            // Admin: Open salary form
            else if ("/new".equals(action)) {

                if (!"ADMIN".equalsIgnoreCase(role)) {
                    res.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }

                req.setAttribute("employees",
                        employeeService.getAllEmployees());

                show(req, res, "salary-form");

            }

            else {
                res.sendError(HttpServletResponse.SC_NOT_FOUND);
            }

        } catch (EmployeeException e) {

            error(req, res, e.getMessage());

        } catch (Exception e) {

            throw new ServletException("Unable to process salary request.", e);
        }
    }

    // POST REQUEST
    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null ||
            session.getAttribute("employeeId") == null) {

            res.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String role = String.valueOf(session.getAttribute("role"));

        if (!"ADMIN".equalsIgnoreCase(role)) {
            res.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String action = req.getPathInfo();

        try {

            if ("/create".equals(action)) {

                Salary s = new Salary();

                s.setEmployeeId(
                    Integer.parseInt(req.getParameter("employeeId"))
                );

                s.setMonth(req.getParameter("month"));

                s.setBasic(
                    new BigDecimal(req.getParameter("basic"))
                );

                s.setAllowances(
                    new BigDecimal(req.getParameter("allowances"))
                );

                s.setDeductions(
                    new BigDecimal(req.getParameter("deductions"))
                );

                salaryService.add(s);

            }

            else if ("/delete".equals(action)) {

                int id = Integer.parseInt(req.getParameter("id"));

                salaryService.delete(id);

            }

            else {

                res.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            res.sendRedirect(req.getContextPath() + "/salaries/list");

        } catch (NumberFormatException e) {

            error(req, res, "Invalid number entered.");

        } catch (DuplicateSalaryException | EmployeeException e) {

            error(req, res, e.getMessage());

        } catch (Exception e) {

            throw new ServletException("Unable to save salary.", e);
        }
    }

    // DISPLAY JSP PAGE
    private void show(HttpServletRequest req,
                      HttpServletResponse res,
                      String view)
            throws ServletException, IOException {

        req.getRequestDispatcher(
            "/WEB-INF/views/" + view + ".jsp"
        ).forward(req, res);
    }

    // DISPLAY ERROR PAGE
    private void error(HttpServletRequest req,
                       HttpServletResponse res,
                       String message)
            throws ServletException, IOException {

        req.setAttribute("error", message);

        show(req, res, "error");
    }
}
