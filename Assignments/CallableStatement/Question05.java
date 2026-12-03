package com.jdbc.Assignments.CallableStatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

//Create a stored procedure to return student marks using OUT parameter.
public class Question05 {

	public static void main(String[] args) {
			
		String url = "jdbc:mysql://localhost:3306/jdbc_Assgn";
		String username = "root";
		String password = "Darshini_2005";
		
		try (
			Connection con = DriverManager.getConnection(url,username,password)
		){
			
			CallableStatement cs =
				    con.prepareCall("{CALL sp_DisplayMark(?,?)}");

				cs.setInt(1, 1);

				cs.registerOutParameter(2, Types.INTEGER);

				cs.execute();

				int mark = cs.getInt(2);

				System.out.println("Student Mark: " + mark);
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

