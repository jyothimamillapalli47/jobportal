package model;


public class JobRecruiterPojo{
	
	String name,email,phone,pswd,degree,cmpname,role,loc,recruiter_Id;
	
	public JobRecruiterPojo() {
		
	}
	
	public JobRecruiterPojo(String name, String email, String phone, String pswd, String degree, String cmpname,
			String role, String loc,String recruiter_Id) {
		super();
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.pswd = pswd;
		this.degree = degree;
		this.cmpname = cmpname;
		this.role = role;
		this.loc = loc;
		this.recruiter_Id=recruiter_Id;
	}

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

	public String getPswd() {
		return pswd;
	}

	public void setPswd(String pswd) {
		this.pswd = pswd;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public String getCmpname() {
		return cmpname;
	}

	public void setCmpname(String cmpname) {
		this.cmpname = cmpname;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getLoc() {
		return loc;
	}

	public void setLoc(String loc) {
		this.loc = loc;
	}

	public String getRecruiter_Id() {
		return recruiter_Id;
	}

	public void setRecruiter_Id(String recruiter_Id) {
		this.recruiter_Id = recruiter_Id;
	}
	
	

}
