package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AllAppliedrDAO {
	
	Connection con;
	Statement stmt;
	
	public AllAppliedrDAO() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jobportalsdb", "root", "Teja@116");
		stmt = con.createStatement();
	}

	public List<AllAppliedlistForRecruitersPojo> getAllJobSeekers(String r_id) throws SQLException
	{
		String q= "select jobseeker.name,jobseeker.email,jobseeker.phone,jobsposted.companyname,\r\n"
				+ "jobrecruiter.recruiter_id,jobsposted.location,jobsposted.rolesreq,jobsposted.vacancies,\r\n"
				+ "applications.applied_date from applications\r\n"
				+ "inner join jobseeker on applications.applicant_mail=jobseeker.email\r\n"
				+ "inner join jobsposted on applications.job_id = jobsposted.s_no\r\n"
				+ "inner join jobrecruiter on applications.recruiter_id=jobrecruiter.recruiter_id\r\n"
				+ "and jobrecruiter.recruiter_id='"+r_id+"'";
		ResultSet rs= stmt.executeQuery(q);
		List<AllAppliedlistForRecruitersPojo> rappliedjobs = new ArrayList<AllAppliedlistForRecruitersPojo>();
		while(rs.next())
		{
			AllAppliedlistForRecruitersPojo asp = new AllAppliedlistForRecruitersPojo();
			
			asp.setName(rs.getString(1));
			asp.setEmail(rs.getString(2));
			asp.setPhone(rs.getString(3));
			asp.setCompanyname(rs.getString(4));
			asp.setR_id(rs.getString(5));
			asp.setLoc(rs.getString(6));
			asp.setRoles_req(rs.getString(7));
			asp.setVacancies(rs.getInt(8));
			asp.setApplied_date(rs.getTimestamp(9));
			
			
			rappliedjobs.add(asp);
			
		}
		System.out.println("All cleared");

		return rappliedjobs;
	}

}
