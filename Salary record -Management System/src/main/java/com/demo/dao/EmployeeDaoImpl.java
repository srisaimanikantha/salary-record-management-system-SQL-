package com.demo.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.demo.model.Employee;
import com.demo.util.DBConnection;

public class EmployeeDaoImpl implements EmployeeDao {

	@Override
	public boolean register(Employee e) throws Exception {
		String sql = "INSERT INTO employees (fullname, email, password, contact, role) VALUES (?,?,?,?,'EMPLOYEE')";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, e.getFullName());
			ps.setString(2, e.getEmail());
			ps.setString(3, e.getPassword());
			ps.setString(4, e.getContact());
			return ps.executeUpdate() > 0;
		}
	}

	@Override
	public Employee findByEmail(String email) throws Exception {
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement("SELECT * FROM employees WHERE email=?")) {
			ps.setString(1, email);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? map(rs) : null;
			}
		}
	}

	@Override
	public Employee getEmployeeById(int id) throws Exception {
		String sql = "SELECT * FROM employees WHERE id=? AND role='EMPLOYEE'";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? map(rs) : null;
			}
		}
	}

	@Override
	public List<Employee> getAllEmployees() throws Exception {
		List<Employee> list = new ArrayList<>();
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement("SELECT * FROM employees WHERE role='EMPLOYEE'");
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) list.add(map(rs));
		}
		return list;
	}

	@Override
	public boolean updateEmployee(Employee e) throws Exception {
		String sql = "UPDATE employees SET fullname=?, email=?, contact=? WHERE id=? AND role='EMPLOYEE'";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, e.getFullName());
			ps.setString(2, e.getEmail());
			ps.setString(3, e.getContact());
			ps.setInt(4, e.getId());
			return ps.executeUpdate() > 0;
		}
	}

	@Override
	public boolean deleteEmployee(int id) throws Exception {
		String sql = "DELETE FROM employees WHERE id=? AND role='EMPLOYEE'";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		}
	}

	@Override
	public boolean isEmailExists(String email, int excludeId) throws Exception {
		String sql = "SELECT id FROM employees WHERE email=? AND id<>?";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, email);
			ps.setInt(2, excludeId);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		}
	}

	@Override
	public int getTotalEmployees() throws Exception {
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM employees WHERE role='EMPLOYEE'");
				ResultSet rs = ps.executeQuery()) {
			return rs.next() ? rs.getInt(1) : 0;
		}
	}

	private Employee map(ResultSet rs) throws SQLException {
		Employee e = new Employee(rs.getString("fullname"), rs.getString("email"),
				rs.getString("password"), rs.getString("contact"));
		e.setId(rs.getInt("id"));
		e.setRole(rs.getString("role"));
		return e;
	}
}