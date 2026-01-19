package model;

import java.sql.Date;
import java.sql.SQLException;

public class JobsPostedPojo {
	
	
	String companyname,location,rolesreq,vacancies,jobtype,salary,recruiter_id;
	
	Date startdate,enddate;
	
	public JobsPostedPojo()  {
			
	}

	public JobsPostedPojo(String companyname, String location, String rolesreq, String vacancies, String jobtype,
			String salary, String recruiter_id, Date startdate, Date enddate) {
		
		this.companyname = companyname;
		this.location = location;
		this.rolesreq = rolesreq;
		this.vacancies = vacancies;
		this.jobtype = jobtype;
		this.salary = salary;
		this.recruiter_id = recruiter_id;
		this.startdate = startdate;
		this.enddate = enddate;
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

	public Date getStartdate() {
		return startdate;
	}

	public void setStartdate(Date startdate) {
		this.startdate = startdate;
	}

	public Date getEnddate() {
		return enddate;
	}

	public void setEnddate(Date enddate) {
		this.enddate = enddate;
	}

	public String getRecruiter_id() {
		return recruiter_id;
	}

	public void setRecruiter_id(String recruiter_id) {
		this.recruiter_id = recruiter_id;
	}

}
