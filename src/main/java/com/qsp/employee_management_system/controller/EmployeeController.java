package com.qsp.employee_management_system.controller;

import java.util.List;
import java.util.Scanner;

import com.qsp.employee_management_system.dao.EmployeeDao;
import com.qsp.employee_management_system.entity.Employee;

public class EmployeeController {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		EmployeeDao dao = new EmployeeDao();

		while (true) {

			System.out.println("Welcome to Employee - Management - System");
			System.out.println("==========================================");
			System.out.println("1. For Insert Employee Details");
			System.out.println("2. For Fetch All Employee Details");
			System.out.println("3. For Fetch Employee Details Based On Id");
			System.out.println("4.For delete a record based on ID");
			System.out.println("5.Update a record based on ID");
			System.out.println("6.For Exit");
			System.out.println("Please enter your choice");

			int choice = sc.nextInt();

			switch (choice) {

			case 1: {
				System.out.println("----Please enter EmpID----");
				int empid = sc.nextInt();
				sc.nextLine();

				System.out.println("----Please enter Name----");
				String name = sc.nextLine();

				System.out.println("----Please enter Email----");
				String email = sc.nextLine();

				System.out.println("----Please enter Salary----");
				double salary = sc.nextDouble();

				System.out.println("----Please enter Age----");
				int age = sc.nextInt();

				Employee emp = new Employee();
				emp.setEmpid(empid);
				emp.setName(name);
				emp.setEmail(email);
				emp.setSalary(salary);
				emp.setAge(age);

				boolean b = dao.saveEmployee(emp);

				if (b) {
					System.out.println("Data inserted");
				} else {
					System.out.println("Data not inserted");
				}
				break;
			}

			case 2: {
				System.out.println("-----Employee Details-----");

				List<Employee> emp = dao.getAllEmployee();
				if (emp != null) {
					for (Employee e : emp) {
						System.out.println(e.getEmpid());
						System.out.println(e.getName());
						System.out.println(e.getEmail());
						System.out.println(e.getSalary());
						System.out.println(e.getAge());
						System.out.println("--------------------------");
					}
				} else {
					System.err.println("Employee table is empty");
				}
				break;
			}

			case 3: {
				System.out.println("Enter employee id to fetch");
				int id = sc.nextInt();

				Employee emp = dao.getEmployeeById(id);

				if (emp != null) {
					System.out.println("Empid :" + emp.getEmpid());
					System.out.println("Name :" + emp.getName());
					System.out.println("Email :" + emp.getEmail());
					System.out.println("Salary :" + emp.getSalary());
					System.out.println("Age :" + emp.getAge());
				} else {
					System.out.println("Given id is not found");
				}
				break;
			}

			case 4: {
				System.out.println("Enter the Empid");
				int empid = sc.nextInt();
				boolean b = dao.deleteEmployeeById(empid);
				if (b) {
					System.out.println("Data is deleted");
				} else {
					System.out.println("Data Not Found!");
				}
				break;
			}

			case 5: {
				System.out.println("Enter the Id:");
				int empid = sc.nextInt();
				sc.nextLine();

				System.out.println("What do you want to update?");
				System.out.println("1. Name");
				System.out.println("2. Email");
				System.out.println("3. Salary");
				System.out.println("4. Age");

				int updateChoice = sc.nextInt();
				sc.nextLine();

				boolean d = false;

				switch (updateChoice) {

				case 1:
					System.out.println("Enter new Name:");
					String name = sc.nextLine();
					d = dao.updateEmployeeById(empid, "name", name);
					break;

				case 2:
					System.out.println("Enter new Email:");
					String email = sc.nextLine();
					d = dao.updateEmployeeById(empid, "email", email);
					break;

				case 3:
					System.out.println("Enter new Salary:");
					double salary = sc.nextDouble();
					d = dao.updateEmployeeById(empid, "salary", salary);
					break;

				case 4:
					System.out.println("Enter new Age:");
					int age = sc.nextInt();
					d = dao.updateEmployeeById(empid, "age", age);
					break;

				default:
					System.out.println("Invalid choice");
					break;
				}

				if (d) {
					System.out.println("Value Updated");
				} else {
					System.out.println("Id Not found or Update failed");
				}

				break;
			}

			case 6: {
				System.out.println("Successfully exit");
				sc.close();
				System.exit(0);
			}

			default: {
				System.err.println("Please enter valid Choice");
			}
			}
		}
	}
}