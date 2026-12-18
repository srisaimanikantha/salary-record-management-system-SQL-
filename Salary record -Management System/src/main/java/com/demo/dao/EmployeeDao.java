package com.demo.dao;

import java.util.List;
import com.demo.model.Employee;

public interface EmployeeDao {
	boolean register(Employee employee) throws Exception;
	Employee findByEmail(String email) throws Exception;
	List<Employee> getAllEmployees() throws Exception;
	Employee getEmployeeById(int id) throws Exception;
	boolean updateEmployee(Employee employee) throws Exception;
	boolean deleteEmployee(int id) throws Exception;
	boolean isEmailExists(String email, int excludeId) throws Exception;
	int getTotalEmployees() throws Exception;
}