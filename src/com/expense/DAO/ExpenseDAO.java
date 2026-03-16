package com.expense.DAO;

import java.sql.*;

import com.expense.model.Expense;
import com.expense.util.DBConnection;

public class ExpenseDAO {
	
	public void addExpense(Expense e) {
		
		
		try {
			Connection con = DBConnection.getConnection();
			
			String query = "Insert into expenses(title, amount, category, date) values(?, ?, ?, ?)";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			ps.setString(1, e.getTitle());
			ps.setDouble(2, e.getAmount());
			ps.setString(3, e.getCategory());
			ps.setString(4, e.getDate());
			
			ps.executeUpdate();
			
			System.out.println("Expense added successfully!");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		
	}
	
	public void viewExpenses() {
		
		try {
			Connection con = DBConnection.getConnection();
			
			String query = "select * from expenses";
			
			Statement st = con.createStatement();
			
			ResultSet rs = st.executeQuery(query);
			
			while(rs.next()) { 
				System.out.println(rs.getInt("id") + " " + 
			rs.getString("title") + " " +
			rs.getDouble("amount") + " " +
			rs.getString("category") + " " +
			rs.getDate("date")) ;
			}
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		
	}
	
	public void viewExpensesByCategory(String category) {
		try {
			Connection con = DBConnection.getConnection();
			
			String query = "select * from expenses where category = ?";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			ps.setString(1, category);
			
			ResultSet rs = ps.executeQuery();
			
			
			while(rs.next()) { 
				System.out.println(rs.getInt("id") + " " + 
			rs.getString("title") + " " +
			rs.getDouble("amount") + " " +
			rs.getDate("date")) ;
			}
			
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		
	}
	
	public void getTotalExpenses() {
		
		try {
			Connection con = DBConnection.getConnection();
			
			String query = "select SUM(amount) from expenses";
			
			Statement st = con.createStatement();
			
			ResultSet rs = st.executeQuery(query);
			
			while(rs.next()) {
				System.out.println("Total Expenses: " + rs.getDouble(1));
			}
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		
	}
	
	public void deleteExpense(int id) {
		
		try {
			Connection con = DBConnection.getConnection();
			
			String query = "delete from expenses where id = ?";
			
			PreparedStatement ps = con.prepareStatement(query);
			
			ps.setInt(1, id);
			
			ps.executeUpdate();
			
			System.out.println("Expense deleted Successfully!");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}

}
