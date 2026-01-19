package model;

import java.util.Date;
import java.sql.*;

public class ApplicationsPojo {
	
	int job_id;
	String applicant_mail,recruiter_id;
	Timestamp date;
	
	
	public ApplicationsPojo() {
		
	}
	
	public ApplicationsPojo(int job_id, String applicant_mail, String recruiter_id,Timestamp date) {
		
		this.job_id = job_id;
		this.applicant_mail = applicant_mail;
		this.recruiter_id = recruiter_id;
		this.date = date;
	}
	public int getJob_id() {
		return job_id;
	}
	public void setJob_id(int job_id) {
		this.job_id = job_id;
	}
	public String getApplicant_mail() {
		return applicant_mail;
	}
	public void setApplicant_mail(String applicant_mail) {
		this.applicant_mail = applicant_mail;
	}
	public String getRecruiter_id() {
		return recruiter_id;
	}
	public void setRecruiter_id(String recruiter_id) {
		this.recruiter_id = recruiter_id;
	}

	public Timestamp getDate() {
		return date;
	}

	public void setDate(Timestamp date) {
		this.date = date;
	}
	
	
	
	

}
