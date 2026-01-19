package model;

public class JobSeekerPojo {
	
	String name,email,address,pswd,phone,degree,jobtype,gender;
	
	
	public JobSeekerPojo() {
		
	}
	
	public JobSeekerPojo(String name, String email, String address, String pswd, String phone, String degree,
			String jobtype, String gender) {
		super();
		this.name = name;
		this.email = email;
		this.address = address;
		this.pswd = pswd;
		this.phone = phone;
		this.degree = degree;
		this.jobtype = jobtype;
		this.gender = gender;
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

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPswd() {
		return pswd;
	}

	public void setPswd(String pswd) {
		this.pswd = pswd;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public String getJobtype() {
		return jobtype;
	}

	public void setJobtype(String jobtype) {
		this.jobtype = jobtype;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}
	
	

}
