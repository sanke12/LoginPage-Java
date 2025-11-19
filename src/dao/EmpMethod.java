package dao;

import java.util.List;

import pojo.Employee;

public interface EmpMethod {
	boolean registerEmp(Employee emp);
	boolean loginEmp(String empEmail, String password);
//	boolean deleteEmp(String empID);
//	boolean updateEmp(Employee emp1);
//	boolean searchEmpByEmail(String emailId);
    List<Employee> getAllEmployee();
	
	
}
