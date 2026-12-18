package com.demo.bootstrap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import com.demo.util.DBConnection;

public class AdminBootstrap {
	public static void main(String[] args) throws Exception {
		String sql = "INSERT INTO employees (fullname,email,password,contact,role) "
				+ "VALUES ('Portal Admin','Mani@admin.com','Mani@123','9999999999','ADMIN')";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.executeUpdate();
			System.out.println("Admin account created!");
		}
	}
}