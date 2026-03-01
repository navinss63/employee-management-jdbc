package com.qsp.employee_management_system.connection;

import java.sql.SQLException;
import java.lang.*;
import java.sql.*;
import java.util.*;
import java.sql.DriverManager;



public class GetConnection {
public static Connection getConnectionObj() {
	//Replace with your Database name
	String url="jdbc:postgresql://localhost:5432/Your- Database Name";
	//Replace with your User name
	String user="Your - name";
	//Replace with your Database Password
	String pwd="Your - password";
	try {
		Class.forName("org.postgresql.Driver");
		
        Connection con =  DriverManager.getConnection(url,user,pwd);
       return con;
	}
	catch(ClassNotFoundException e) {
		e.printStackTrace();
	}
	catch(SQLException s)
	{
		s.printStackTrace();
	}
	
	return null;
}
}
