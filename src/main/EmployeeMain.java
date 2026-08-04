package main;

import java.util.Scanner;
import service.EmployeeService;
import util.ConsoleDesign;

public class EmployeeMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		EmployeeService service = new EmployeeService();
		
		ConsoleDesign.welcome();
		

		while (true) {

			ConsoleDesign.title();
			ConsoleDesign.menu();

			int choice = sc.nextInt();

			switch (choice) {

			case 1:
				service.addEmployee();
				break;

			case 2:
				service.viewEmployees();
				break;

			case 3:
				service.searchEmployee();
				break;
			case 4:
				service.updateEmployee();
				break;

			case 5:
				service.deleteEmployee();
				break;
			case 6:
				service.sortByName();
				break;

			case 7:
				service.sortBySalary();
				break;

			case 8:
				service.searchByDepartment();
				break;
			case 9:
				service.countEmployees();
				break;

			case 10:
				service.highestSalaryEmployee();
				break;
			case 11:
				service.lowestSalaryEmployee();
				break;

			case 12:
				ConsoleDesign.exit();
				System.exit(0);
				sc.close();
				

			default:
				System.out.println("Invalid Choice");

			}
		}
	}
}