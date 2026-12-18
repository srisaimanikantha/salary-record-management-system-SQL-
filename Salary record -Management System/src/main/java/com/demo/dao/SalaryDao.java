package com.demo.dao;

import java.util.List;
import com.demo.model.Salary;

public interface SalaryDao {
	void add(Salary s) throws Exception;
	List<Salary> find(Integer employeeId) throws Exception;
	boolean delete(int id) throws Exception;
}