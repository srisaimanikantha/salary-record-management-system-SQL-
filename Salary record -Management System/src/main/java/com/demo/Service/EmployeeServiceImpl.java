package com.demo.Service;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import com.demo.dao.*;
import com.demo.exception.*;
import com.demo.model.Employee;

public class EmployeeServiceImpl implements EmployeeService {
	private final EmployeeDao dao = new EmployeeDaoImpl();

	@Override
	public void register(Employee e) throws DuplicateEmailException, EmployeeException {
		validate(e);
		if (e.getPassword() == null || e.getPassword().length() < 8)
			throw new EmployeeException("Password must be at least 8 characters.");
		try {
			dao.register(e);
		} catch (SQLIntegrityConstraintViolationException ex) {
			throw new DuplicateEmailException("Email is already registered.");
		} catch (Exception ex) {
			throw new EmployeeException("Registration failed.", ex);
		}
	}

	@Override
	public Employee login(String email, String password) throws InvalidCredentialException, EmployeeException {
		if (email == null || password == null || email.isBlank() || password.isBlank())
			throw new InvalidCredentialException("Please enter email and password.");
		Employee e;
		try {
			e = dao.findByEmail(email.trim());
		} catch (Exception ex) {
			throw new EmployeeException("Login failed.", ex);
		}
		if (e == null || !password.equals(e.getPassword()))
			throw new InvalidCredentialException("Invalid email or password.");
		return e;
	}

	@Override
	public List<Employee> getAllEmployees() throws EmployeeException {
		try {
			return dao.getAllEmployees();
		} catch (Exception ex) {
			throw new EmployeeException("Unable to fetch employees.", ex);
		}
	}

	@Override
	public Employee getEmployeeById(int id) throws EmployeeNotFoundException, EmployeeException {
		Employee e;
		try {
			e = dao.getEmployeeById(id);
		} catch (Exception ex) {
			throw new EmployeeException("Unable to fetch employee.", ex);
		}
		if (e == null) throw new EmployeeNotFoundException("Employee record not found.");
		return e;
	}

	@Override
	public void updateEmployee(Employee e) throws DuplicateEmailException, EmployeeNotFoundException, EmployeeException {
		validate(e);
		boolean updated;
		try {
			if (dao.isEmailExists(e.getEmail(), e.getId()))
				throw new DuplicateEmailException("This email belongs to another employee.");
			updated = dao.updateEmployee(e);
		} catch (DuplicateEmailException ex) {
			throw ex;
		} catch (Exception ex) {
			throw new EmployeeException("Update failed.", ex);
		}
		if (!updated) throw new EmployeeNotFoundException("Employee record not found.");
	}

	@Override
	public void deleteEmployee(int id) throws EmployeeNotFoundException, EmployeeException {
		boolean deleted;
		try {
			deleted = dao.deleteEmployee(id);
		} catch (Exception ex) {
			throw new EmployeeException("Delete failed.", ex);
		}
		if (!deleted) throw new EmployeeNotFoundException("Employee record not found.");
	}

	@Override
	public int getTotalEmployees() throws EmployeeException {
		try {
			return dao.getTotalEmployees();
		} catch (Exception ex) {
			throw new EmployeeException("Unable to count employees.", ex);
		}
	}

	private void validate(Employee e) throws EmployeeException {
		if (e.getFullName() == null || e.getFullName().trim().length() < 3)
			throw new EmployeeException("Full name must be at least 3 characters.");
		if (e.getEmail() == null || !e.getEmail().matches("[A-Za-z0-9+._-]+@[A-Za-z0-9._-]+"))
			throw new EmployeeException("Enter a valid email.");
		if (e.getContact() != null && !e.getContact().isBlank() && !e.getContact().matches("[6-9][0-9]{9}"))
			throw new EmployeeException("Enter a valid 10-digit contact number.");
	}
}