package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AllSeekerjobsDAO {
	
	Connection con;
	Statement stmt;
	
	public AllSeekerjobsDAO() throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jobportalsdb", "root", "Teja@116");
		stmt = con.createStatement();
	}
	
	public List<AllSeekerjobsPojo> getAllMyJobs(String email) throws SQLException
	{
		String q= "select jobsposted.companyname,jobsposted.location,jobsposted.rolesreq,jobsposted.vacancies,\r\n"
				+ "jobsposted.stdate,jobsposted.enddate,jobsposted.jobtype,jobsposted.salary\r\n"
				+ "from jobsposted inner join applications on jobsposted.s_no=applications.job_id and \r\n"
				+ "applications.applicant_mail='"+email+"'";
		ResultSet rs= stmt.executeQuery(q);
		List<AllSeekerjobsPojo> myjobs = new ArrayList<AllSeekerjobsPojo>();
		while(rs.next())
		{
			AllSeekerjobsPojo asp = new AllSeekerjobsPojo();
			
			asp.setCompanyname(rs.getString(1));
			asp.setLocation(rs.getString(2));
			asp.setRolesreq(rs.getString(3));
			asp.setVacancies(rs.getString(4));
			asp.setStdate(rs.getDate(5));
			asp.setEnddate(rs.getDate(6));
			asp.setJobtype(rs.getString(7));
			asp.setSalary(rs.getString(8));
			
			myjobs.add(asp);
			
		}

		return myjobs;
	}

}
