package model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AllSeekerjobsPojo {

	String companyname, location, rolesreq, vacancies, jobtype, salary;
	
	Date stdate, enddate;

	public AllSeekerjobsPojo() {
	}

	public AllSeekerjobsPojo(String companyname, String location, String rolesreq, String vacancies, Date stdate,
			Date enddate, String jobtype, String salary) {
		super();
		this.companyname = companyname;
		this.location = location;
		this.rolesreq = rolesreq;
		this.vacancies = vacancies;
		this.stdate = stdate;
		this.enddate = enddate;
		this.jobtype = jobtype;
		this.salary = salary;
	}

	public String getCompanyname() {
		return companyname;
	}

	public void setCompanyname(String companyname) {
		this.companyname = companyname;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getRolesreq() {
		return rolesreq;
	}

	public void setRolesreq(String rolesreq) {
		this.rolesreq = rolesreq;
	}

	public String getVacancies() {
		return vacancies;
	}

	public void setVacancies(String vacancies) {
		this.vacancies = vacancies;
	}



	public String getJobtype() {
		return jobtype;
	}

	public void setJobtype(String jobtype) {
		this.jobtype = jobtype;
	}

	public String getSalary() {
		return salary;
	}

	public void setSalary(String salary) {
		this.salary = salary;
	}

	public Date getStdate() {
		return stdate;
	}

	public void setStdate(Date stdate) {
		this.stdate = stdate;
	}

	public Date getEnddate() {
		return enddate;
	}

	public void setEnddate(Date enddate) {
		this.enddate = enddate;
	}
	
	
}
