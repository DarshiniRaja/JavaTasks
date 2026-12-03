package com.jdbc.Assignments.PreparedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Question02 {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/jdbc_Assgn";
		String username = "root";
		String password = "Darshini_2005";
				
		//Accept student ID and update the mark.
		
		try(Connection con = DriverManager.getConnection(url, username, password);
				Scanner sc = new Scanner(System.in);){
			
			System.out.println("Enter the id :");
			int id = sc.nextInt();
			sc.nextLine();
			
			System.out.println("Enter the new mark :");
			int mark = sc.nextInt();
			sc.nextLine();
			
			String sql = "UPDATE Students SET mark = ?  WHERE id  = ?";
			
			PreparedStatement ps  = con.prepareCall(sql);
			
			ps.setInt(1, mark);
			ps.setInt(2,id);
			
			int rows = ps.executeUpdate();
			
			System.out.println(rows + " rows updated");
			
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

		
	}

}




//B. PreparedStatement
//Accept student ID, name, mark and city using Scanner and insert the record.
//
//Accept student ID and update the mark.
//
//Accept student ID and display student details.
//
//Accept city and display students from that city.
//
//Accept student ID and delete the record.





