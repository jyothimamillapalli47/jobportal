package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class JobRecruiterDAO {

	Connection con;
	Statement stmt;
	
	public JobRecruiterDAO() throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jobportalsdb", "root", "Teja@116");
		stmt = con.createStatement();
		
	}
	
	
	public void insertIntojrdb(JobRecruiterPojo jrp) throws SQLException
	{
		String q ="insert into jobrecruiter(name,email,phone,password,degree,company_name,role,recruiter_id,loc) "
				+ "values('"+jrp.getName()+"','"+jrp.getEmail()+"','"+jrp.getPhone()
		+"','"+jrp.getPswd()+"','"+jrp.getDegree()+"','"+jrp.getCmpname()+"','"+jrp.getRole()+"','"+jrp.getRecruiter_Id()+"','"
		+jrp.getLoc()+"')";
		stmt.executeUpdate(q);
		System.out.println("Data inserted");
	}
	
	
	public List<JobRecruiterPojo> getAllRecruiters() throws SQLException
	{
		
		String q="select * from jobrecruiter";
		ResultSet rs=stmt.executeQuery(q);
		List<JobRecruiterPojo> jrlist=new ArrayList<JobRecruiterPojo>();
		while(rs.next()) {
			JobRecruiterPojo jrp=new JobRecruiterPojo();
			jrp.setName(rs.getString(2));
			jrp.setEmail(rs.getString(3));
			jrp.setPhone(rs.getString(4));
			jrp.setPswd(rs.getString(5));
			jrp.setDegree(rs.getString(6));
			jrp.setCmpname(rs.getString(7));
			jrp.setRole(rs.getString(8));
			jrp.setLoc(rs.getString(10));
			jrp.setRecruiter_Id(rs.getString(9));
			
			jrlist.add(jrp);
		}
		return jrlist;
		
	}
	
	
	
}
