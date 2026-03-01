package com.qsp.employee_management_system.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.qsp.employee_management_system.connection.GetConnection;
import com.qsp.employee_management_system.entity.Employee;

public class EmployeeDao {

	Connection con = GetConnection.getConnectionObj();

	// insert data into table

	public boolean saveEmployee(Employee emp) {

		String query = "insert into employee values(?,?,?,?,?)";

		try {
			PreparedStatement p = con.prepareStatement(query);
			p.setInt(1, emp.getEmpid());
			p.setString(2, emp.getName());
			p.setString(3, emp.getEmail());
			p.setDouble(4, emp.getSalary());
			p.setInt(5, emp.getAge());

			int row = p.executeUpdate();
			return row > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return false;

	}

	// design a method to fetch

	public List<Employee> getAllEmployee() {
		String sql = "select * from employee";
		List<Employee> empList = new ArrayList<Employee>();

		try {
			PreparedStatement p = con.prepareStatement(sql);
			ResultSet set = p.executeQuery();

			while (set.next()) {
				int empid = set.getInt("empid");
				String name = set.getString("name");
				String email = set.getString("email");
				double salary = set.getDouble("salary");
				int age = set.getInt("age");

				// binding data into employee object
				Employee emp = new Employee();
				emp.setEmpid(empid);
				emp.setName(name);
				emp.setEmail(email);
				emp.setSalary(salary);
				emp.setAge(age);

				empList.add(emp);

			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return empList;

	}

	// Design a method to fetch a single record

	public Employee getEmployeeById(int id) {

		String sql = "select * from employee where empid=?";

		try {
			PreparedStatement pstm = con.prepareStatement(sql);

			pstm.setInt(1, id);
			ResultSet set = pstm.executeQuery();

			if (set.next()) {
				int empid = set.getInt("empid");
				String name = set.getString("name");
				String email = set.getString("email");
				double salary = set.getDouble("salary");
				int age = set.getInt("age");

				// bind data into object
				Employee e = new Employee();
				e.setEmpid(empid);
				e.setName(name);
				e.setEmail(email);
				e.setSalary(salary);
				e.setAge(age);

				return e;

			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return null;
	}

	// design a method to delete employee details based on empid
	public boolean deleteEmployeeById(int id) {
		String sql = "delete from employee where empid=?";
		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setInt(1, id);
			int row = pstm.executeUpdate();
			return row > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	// design a method to perform updation:
	public boolean updateEmployeeById(int id, String columnName, Object value) {

		String sql = "update employee set " + columnName + " = ? where empid = ?";

		try (PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setObject(1, value);
			ps.setInt(2, id);

			int row = ps.executeUpdate();
			return row > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

}
