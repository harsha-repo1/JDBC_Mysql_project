package com.project;

import java.util.Scanner;

public class EMSProject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		EmployeeDAO dao = new EmployeeDAO();
		while (true) {
			System.out.println("***********************************************");
			System.out.println("************************************************");
			System.out.println("***********Employee Management system**********");
			System.out.println("************** 1. Add Employee ***************");
			System.out.println("*********** 2. View All  Employees **********");
			System.out.println("*********** 3. Search Employees **********");
			System.out.println("***********     4. Update salary   **********");
			System.out.println("*********** 5. Email UPdation **********");
			System.out.println("*********** 6. Delete  Employee **********");
			System.out.println("***********     7. Exit          **********");
			System.out.println("***********************************************");
			System.out.println("************************************************");

			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				System.out.println("enter your name :");
				String name = sc.next();
				System.out.println("enter your email :");
				String email = sc.next();
				System.out.println("enter your pass :");
				String password = sc.next();
				System.out.println("enter your salary :");
				Double salary = sc.nextDouble();
				dao.addEmployee(name,email,password,salary);
				break;
			case 2:
				dao.viewAllEmployees();
				break;
			case 3:
				System.out.println("enter id : ");
				int id = sc.nextInt();
				dao.searchEmployee(id);
				 break;

			case 4:
				System.out.println("enter id : ");
			    id = sc.nextInt();
			    System.out.println("enter your salary :");
				 salary = sc.nextDouble();
				 dao.updateSalary(id,salary);
				 break;

			case 5:
				System.out.println("enter id : ");
			    id = sc.nextInt();System.out.println("enter your email :");
				 email = sc.next();
				 dao.updateEmail(id,email);
				 break;
			case 6:
				System.out.println("enter id : ");
			    id = sc.nextInt();
			    dao.deleteEmployee(id);
				 break;

			case 7:
				return;

			}

		}
	}

}
