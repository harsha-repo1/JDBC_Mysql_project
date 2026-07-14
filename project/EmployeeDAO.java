package com.project;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAO {
	Connection connection = null;

	public void addEmployee(String name, String email, String password, double salary) {

		connection = ConnectionManager.getConnection();
		String query = "insert into employee(name,email,password,salary) values(?,?,?,?)";
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setString(1,name);
			statement.setString(2,email);
			statement.setString(3,password);
			statement.setDouble(4,salary);
			int count = statement.executeUpdate();
			if(count!=0) {
				connection.commit();
				System.out.println("record inserted successfully");
			}
			else {
				connection.rollback();
				System.out.println("enter proper vlaues");
			}


			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void viewAllEmployees() {
		Connection connection = ConnectionManager.getConnection();
		try {
			connection.setAutoCommit(true);
			String query = "select * from employee";
			PreparedStatement statement = connection.prepareStatement(query);
			ResultSet set = statement.executeQuery();
			while(set.next()) {
				System.out.print(set.getInt(1)+" ");
				System.out.print(set.getString(2)+" ");
				System.out.print(set.getString(3)+" ");
				System.out.print(set.getString(4)+" ");
				System.out.print(set.getDouble(5)+" ");
				System.out.println();

				
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
	}

	public void searchEmployee(int id) {
		Connection connection = ConnectionManager.getConnection();
		try {
			connection.setAutoCommit(true);
			String query = "select * from employee where id=?";
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setInt(1, id);
			ResultSet set = statement.executeQuery();
			if(set.next()) {
				System.out.print(set.getInt(1)+" ");
				System.out.print(set.getString(2)+" ");
				System.out.print(set.getString(3)+" ");
				System.out.print(set.getString(4)+" ");
				System.out.print(set.getDouble(5)+" ");
				System.out.println();

				
			}else {
				System.out.println("employee nto found");
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		
	}

	public void updateSalary(int id, Double salary) {

		connection = ConnectionManager.getConnection();
		String query = "update employee set salary = ? where id =?";
		try {
			PreparedStatement statement = connection.prepareStatement(query);

			statement.setDouble(1,salary);
			statement.setInt(2,id);
			int count = statement.executeUpdate();
			if(count!=0) {
				connection.commit();
				System.out.println("record updated successfully");
			}
			else {
				connection.rollback();
				System.out.println("error in updating record....");
			}


			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void updateEmail(int id, String email) {

		connection = ConnectionManager.getConnection();
		String query = "update employee set email = ? where id =?";
		try {
			PreparedStatement statement = connection.prepareStatement(query);

			statement.setString(1,email);
			statement.setInt(2,id);
			int count = statement.executeUpdate();
			if(count!=0) {
				connection.commit();
				System.out.println("email updated successfully");
			}
			else {
				connection.rollback();
				System.out.println("error in updating email....");
			}


			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	public void deleteEmployee(int id) {

		connection = ConnectionManager.getConnection();
		String query = "delete from  employee where id =?";
		try {
			PreparedStatement statement = connection.prepareStatement(query);


			statement.setInt(1,id);
			int count = statement.executeUpdate();
			if(count!=0) {
				connection.commit();
				System.out.println("record deleted successfully");
			}
			else {
				connection.rollback();
				System.out.println("error in removing record....");
			}


			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	

}
