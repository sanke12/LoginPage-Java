package pojo;

public class Employee {
	private int empId;
	private String email;
	private String password;
	private double sal;
	private String contact;
	private String loc;
	
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(int empId, String email, String password, double sal, String contact, String loc) {
		super();
		this.empId = empId;
		this.email = email;
		this.password = password;
		this.sal = sal;
		this.contact = contact;
		this.loc = loc;
	}
	

	public Employee(String email, String password, double sal, String contact, String loc) {
		super();
		this.email = email;
		this.password = password;
		this.sal = sal;
		this.contact = contact;
		this.loc = loc;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public double getSal() {
		return sal;
	}

	public void setSal(double sal) {
		this.sal = sal;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getLoc() {
		return loc;
	}

	public void setLoc(String loc) {
		this.loc = loc;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", email=" + email + ", password=" + password + ", sal=" + sal
				+ ", contact=" + contact + ", loc=" + loc + "]";
	}
	
	
}
