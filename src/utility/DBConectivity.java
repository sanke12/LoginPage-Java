package utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConectivity {
 public static Connection getConnection() {
	 Connection con =null;
	 try {
		 Class.forName("com.mysql.cj.jdbc.Driver");
		 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/DB", "root", "Sankets2498@");
	 }
	 catch(Exception e) {
		 e.printStackTrace();
	 }
	 return con;
 }
}
