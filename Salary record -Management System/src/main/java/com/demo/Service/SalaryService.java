package com.demo.Service;

import java.util.List;
import com.demo.exception.*;
import com.demo.model.Salary;

public interface SalaryService {
	void add(Salary s) throws DuplicateSalaryException, EmployeeException;
	List<Salary> find(Integer employeeId) throws EmployeeException;
	void delete(int id) throws EmployeeException;
}