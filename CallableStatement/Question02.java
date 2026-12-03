package com.jdbc.Assignments.CallableStatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


//Create a stored procedure to update student marks.
public class Question02 {

	public static void main(String[] args) {
			
		String url = "jdbc:mysql://localhost:3306/jdbc_Assgn";
		String username = "root";
		String password = "Darshini_2005";
		
		try (
			Connection con = DriverManager.getConnection(url,username,password)
		){
			
			 // Step 2: CallableStatement
            CallableStatement cs =
                con.prepareCall("{CALL sp_UpdateMark(?,?)}");

            // Step 3: Pass parameters
            cs.setInt(1, 6);
            cs.setInt(2 ,300);
         
            // Step 4: Execute procedure
            cs.executeUpdate();

            System.out.println("Mark updated successfully!");

            // Step 5: Close resources
            cs.close();
            con.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}


//
//C. CallableStatement
//Create a stored procedure to insert a student.
//
//Create a stored procedure to update student marks.
//
//Create a stored procedure to delete a student.
//
//Create a stored procedure to display student details using IN parameter.
//
//Create a stored procedure to return student marks using OUT parameter.
