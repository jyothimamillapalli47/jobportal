package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JobSeekerDAO {
	Connection con;
	Statement stmt;
	public JobSeekerDAO() throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jobportalsdb", "root", "Teja@116");
		 stmt = con.createStatement();
	}
	
	public void insertintoJSDB(JobSeekerPojo jsp) throws SQLException
	{
		String q = "insert into jobseeker (name,email,phone,password,degree,jobtype,address,gender) values('"+jsp.getName()+"','"+jsp.getEmail()+"','"+jsp.getPhone()+"','"
				+jsp.getPswd()+"','"+jsp.getDegree()+"','"+jsp.getJobtype()+"','"+jsp.getAddress()+"','"+
				jsp.getGender()+"')";
		stmt.executeUpdate(q);
	}
	
	
	public List<JobSeekerPojo> getAllSeekers() throws SQLException
	{
		String q = "select * from jobseeker";
		ResultSet rs = stmt.executeQuery(q);
		List<JobSeekerPojo> jslist = new ArrayList<JobSeekerPojo>();
		while (rs.next()) {
			JobSeekerPojo jsp = new JobSeekerPojo();
			jsp.setName(rs.getString(2));
			jsp.setEmail(rs.getString(3));
			jsp.setPhone(rs.getString(4));
			jsp.setPswd(rs.getString(5));
			jsp.setDegree(rs.getString(6));
			jsp.setJobtype(rs.getString(7));
			jsp.setAddress(rs.getString(8));
			jsp.setGender(rs.getString(9));
			
			jslist.add(jsp);
			
		}
		return jslist;
		
	}
	
	

}
