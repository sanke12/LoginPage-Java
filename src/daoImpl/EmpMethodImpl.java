package daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.EmpMethod;
import pojo.Employee;
import utility.DBConectivity;

public class EmpMethodImpl implements EmpMethod{

	Connection con = DBConectivity.getConnection();
	List<Employee> l = new ArrayList<Employee>();
	
	
	@Override
	public boolean registerEmp(Employee emp) {
		try {
			String sql="insert into EMP(empEmail,empPass,empSal,empContect,empLoc)values(?,?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setString(1, emp.getEmail());
			ps.setString(2, emp.getPassword());
			ps.setDouble(3, emp.getSal());
			ps.setString(4, emp.getContact());
			ps.setString(5, emp.getLoc());
			int i = ps.executeUpdate();
			if(i>0) {
				return true;
			}
			else {
				return false;
			}
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
	}


	@Override
	public boolean loginEmp(String empEmail, String password) {
		try {
			String sql ="select * from EMP where empEmail=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, empEmail);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()){
				String compass=rs.getString("empPass");
				return password.equals(compass);
			}
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
	}


	@Override
	public List<Employee> getAllEmployee() {
		try {
			String sql ="select * from EMP";
			PreparedStatement ps =con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
			 Employee emp = new Employee();
			 emp.setEmail(rs.getString(1));
			 emp.setPassword(rs.getString(2));
			 emp.setSal(rs.getDouble(3));
			 emp.setContact(rs.getString(4));
			 emp.setLoc(rs.getString(5));
			 l.add(emp);
			 
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return l;
	}
	

	

	
	
}
