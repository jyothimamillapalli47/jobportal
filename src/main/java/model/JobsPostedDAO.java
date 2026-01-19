package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JobsPostedDAO{

	Connection con;
	Statement stmt;
	public JobsPostedDAO() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jobportalsdb", "root", "Teja@116");
		stmt = con.createStatement();
	}
	
	
	public void postingjobs(JobsPostedPojo jpp) throws SQLException
	{
		String q="insert into jobsposted(companyname,location,rolesreq,vacancies,stdate,enddate,jobtype,salary,recruiter_id"
				+ ") values ('"+jpp.getCompanyname()+"','"+jpp.getLocation()+"','"+jpp.getRolesreq()
				+"','"+jpp.getVacancies()+"','"+jpp.getStartdate()+"','"+jpp.getEnddate()+"','"+jpp.getJobtype()
				+"','"+jpp.getSalary()+"','"+jpp.getRecruiter_id()+"')";
		stmt.executeUpdate(q);
		System.out.println("Data inserted");
	}
	
	
	public List<JobsPostedPojo> getAllJobs() throws SQLException, ClassNotFoundException
	{
		
		String query="select * from jobsposted";
		ResultSet rs =stmt.executeQuery(query);
		
		List<JobsPostedPojo> joblist = new ArrayList<JobsPostedPojo>();
		
		while(rs.next())
		{
			JobsPostedPojo jpp = new JobsPostedPojo();
			
			jpp.setCompanyname(rs.getString(2));
			jpp.setLocation(rs.getString(3));
			jpp.setRolesreq(rs.getString(4));
			jpp.setVacancies(rs.getString(5));
			jpp.setStartdate(rs.getDate(6));
			jpp.setEnddate(rs.getDate(7));
			jpp.setJobtype(rs.getString(8));
			jpp.setSalary(rs.getString(9));
			jpp.setRecruiter_id(rs.getString(10));
			
			joblist.add(jpp);
		}

		return joblist;
		
	}

	public List<JobsPostedPojo> getAppliedJobs(String id) throws SQLException
	{
		String q="select * from jobsposted where recruiter_id='"+id+"'";
		ResultSet rs = stmt.executeQuery(q);
		List<JobsPostedPojo> jobslist = new ArrayList<JobsPostedPojo>();
		while (rs.next()) {
			JobsPostedPojo jpp = new JobsPostedPojo();
			
			jpp.setCompanyname(rs.getString(2));
			jpp.setLocation(rs.getString(3));
			jpp.setRolesreq(rs.getString(4));
			jpp.setVacancies(rs.getString(5));
			jpp.setStartdate(rs.getDate(6));
			jpp.setEnddate(rs.getDate(7));
			jpp.setJobtype(rs.getString(8));
			jpp.setSalary(rs.getString(9));
			jpp.setRecruiter_id(rs.getString(10));
			
			jobslist.add(jpp);
		}
		
		return jobslist;
	}
	
}
