package com.demo.Service;

import java.util.List;
import com.demo.exception.*;
import com.demo.model.Employee;

public interface EmployeeService {
	void register(Employee e) throws DuplicateEmailException, EmployeeException;
	Employee login(String email, String password) throws InvalidCredentialException, EmployeeException;
	List<Employee> getAllEmployees() throws EmployeeException;
	Employee getEmployeeById(int id) throws EmployeeNotFoundException, EmployeeException;
	void updateEmployee(Employee e) throws DuplicateEmailException, EmployeeNotFoundException, EmployeeException;
	void deleteEmployee(int id) throws EmployeeNotFoundException, EmployeeException;
	int getTotalEmployees() throws EmployeeException;
}