package model;

import java.sql.Timestamp;

public class AllAppliedlistForRecruitersPojo {
	
	String name,email,phone,companyname,r_id,loc,roles_req;
	int vacancies;
	Timestamp applied_date;
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getCompanyname() {
		return companyname;
	}
	public void setCompanyname(String companyname) {
		this.companyname = companyname;
	}
	public String getR_id() {
		return r_id;
	}
	public void setR_id(String r_id) {
		this.r_id = r_id;
	}
	public String getLoc() {
		return loc;
	}
	public void setLoc(String loc) {
		this.loc = loc;
	}
	public String getRoles_req() {
		return roles_req;
	}
	public void setRoles_req(String roles_req) {
		this.roles_req = roles_req;
	}
	public int getVacancies() {
		return vacancies;
	}
	public void setVacancies(int vacancies) {
		this.vacancies = vacancies;
	}
	public Timestamp getApplied_date() {
		return applied_date;
	}
	public void setApplied_date(Timestamp applied_date) {
		this.applied_date = applied_date;
	}
	
	

}
