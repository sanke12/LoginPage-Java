package test;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import daoImpl.EmpMethodImpl;
import pojo.Employee;

public class LoginTest {

	public static void main(String[] args) {
		 String email;
		 String password;
		 double sal;
		 String contact;
		 String loc;
		 boolean flag;
		 int choice;
		 
		 Scanner sc = new Scanner(System.in);
		 EmpMethodImpl empImpl=new EmpMethodImpl();
		 
		 System.out.println("Enter your choice: ");
		
		 System.out.println("1.) Register Employee");
		 
		 System.out.println("2.) Login Employee ");
		 System.out.println("3.) Fatch All Employees");
		 choice=sc.nextInt();
		 sc.nextLine();
		 switch(choice) {
		 case 1:{
			 System.out.println("Enter your email: ");
			 email = sc.nextLine();
			 
			 System.out.println("Enter your password: ");
			 password = sc.nextLine();
			
			 System.out.println("Enter your salary: ");
			 sal=sc.nextDouble();
			 sc.nextLine();
			 System.out.println("Enter your contact: ");
			 contact=sc.nextLine();
			
			 System.out.println("Enter your Location: ");
			 loc=sc.nextLine();
			 
			 Employee emp = new Employee(email,password,sal,contact,loc);
			 flag = empImpl.registerEmp(emp);
			 if(flag) {
				 System.out.println("Successfully Register Employee");
			 }
			 else {
				 System.out.println("failed Register");
			 }
			 break;
		 }
		 case 2:{
			 System.out.println("Enter your email: ");
			 email = sc.nextLine();
			 sc.nextLine();
			 System.out.println("Enter your password: ");
			 password = sc.nextLine();
			 
			 flag= empImpl.loginEmp(email, password);
			 if(flag) {
				 System.out.println("Successfully login");
			 }
			 else {
				 System.out.println("Failed login");
			 }
			 break;
		 }
		 
		 case 3:{
			 List<Employee> l= empImpl.getAllEmployee();
			 if(l!=null) {
				 Iterator<Employee> it = l.iterator();
				 while(it.hasNext()) {
					 System.out.println(it.next());
				 }
			 }
			 break;
		 }
		 
		 }
	}

}
