package com.demo.adminCreation;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.demo.util.DBConnection;

public class AdminBootStrap {

	 public static void main(String[] args) throws Exception {

	        String name = "Blood Admin";
	        String email = "admin@gmail.com";
	        String password = "Admin@123";

	        

	        String sql = "INSERT INTO donors "
	                   + "(full_name, email, password, blood_group, mobile_number, city, availability, role) "
	                   + "VALUES(?,?,?,?,?,?,?,?)";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, name);
	            ps.setString(2, email);
	            ps.setString(3, password);
	            ps.setString(4, "O-");
	            ps.setString(5, "9505840150");
	            ps.setString(6, "hyderabad");
	            ps.setString(7, "AVAILABLE");
	            ps.setString(8, "ADMIN");

	            ps.executeUpdate();

	            System.out.println("Admin account created!");
	            System.out.println("Email: " + email);
	            System.out.println("Password: " + password);
	        }
	    }
}
