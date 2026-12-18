
package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.demo.model.Salary;
import com.demo.util.DBConnection;

public class SalaryDaoImpl implements SalaryDao {

    @Override
    public void add(Salary s) throws Exception {

        String sql = "INSERT INTO salaries "
                + "(employee_id, salary_month, basic, allowances, deductions, net_salary) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getEmployeeId());
            ps.setString(2, s.getMonth());
            ps.setBigDecimal(3, s.getBasic());
            ps.setBigDecimal(4, s.getAllowances());
            ps.setBigDecimal(5, s.getDeductions());
            ps.setBigDecimal(6, s.getNetSalary());

            ps.executeUpdate();
        }
    }

    @Override
    public List<Salary> find(Integer employeeId) throws Exception {

        String sql = "SELECT s.*, e.fullname "
                + "FROM salaries s "
                + "JOIN employees e ON e.id = s.employee_id "
                + (employeeId == null ? "" : "WHERE s.employee_id = ? ")
                + "ORDER BY s.salary_month DESC, e.fullname";

        List<Salary> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (employeeId != null) {
                ps.setInt(1, employeeId);
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Salary s = new Salary();

                    s.setId(rs.getInt("id"));
                    s.setEmployeeId(rs.getInt("employee_id"));
                    s.setEmployeeName(rs.getString("fullname"));
                    s.setMonth(rs.getString("salary_month"));
                    s.setBasic(rs.getBigDecimal("basic"));
                    s.setAllowances(rs.getBigDecimal("allowances"));
                    s.setDeductions(rs.getBigDecimal("deductions"));
                    s.setNetSalary(rs.getBigDecimal("net_salary"));

                    list.add(s);
                }
            }
        }

        return list;
    }

    @Override
    public boolean delete(int id) throws Exception {

        String sql = "DELETE FROM salaries WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}
