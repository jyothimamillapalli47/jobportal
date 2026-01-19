package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApplicationsDAO {
	Connection con;
	Statement stmt;
	
	public ApplicationsDAO() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jobportalsdb", "root", "Teja@116");
		stmt = con.createStatement();
	}
	
	public void insertApplications(ApplicationsPojo ap) throws SQLException
	{
		String q= "insert into applications values("+ap.getJob_id()+",'"+ap.getApplicant_mail()+"','"+ap.getRecruiter_id()
		+"','"+ap.getDate()+"')";
		stmt.executeUpdate(q);
	}
	
	
	
	

}
