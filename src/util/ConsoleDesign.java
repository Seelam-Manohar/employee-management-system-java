package util;

public class ConsoleDesign {
	
	public static void welcome() {

		System.out.println("********************************************************");
		System.out.println("        WELCOME TO EMPLOYEE MANAGEMENT SYSTEM");
		System.out.println("********************************************************");
		System.out.println(" Manage Employees Efficiently Using Core Java");
		System.out.println("--------------------------------------------------------");
	}

	// Project Title
	public static void title() {
		System.out.println("");
		System.out.println();
		System.out.println("============================================================");
		System.out.println("               EMPLOYEE MANAGEMENT SYSTEM");
		System.out.println("============================================================");
	}

	// Main Menu
	public static void menu() {

		System.out.println();
		System.out.println("---------------- AVAILABLE OPERATIONS ----------------");

		System.out.println(" 1. Add Employee");
		System.out.println(" 2. View Employees");
		System.out.println(" 3. Search Employee");
		System.out.println(" 4. Update Employee");
		System.out.println(" 5. Delete Employee");

		System.out.println("------------------------------------------------------");

		System.out.println(" 6. Sort By Name");
		System.out.println(" 7. Sort By Salary");
		System.out.println(" 8. Search By Department");

		System.out.println("------------------------------------------------------");

		System.out.println(" 9. Count Total Employees");
		System.out.println("10. Highest Salary Employee");
		System.out.println("11. Lowest Salary Employee");

		System.out.println("------------------------------------------------------");

		System.out.println("12. Exit");

		System.out.println("======================================================");
		System.out.print("Enter Your Choice : ");
	}

	// Divider Line
	public static void line() {

		System.out.println("------------------------------------------------------");
	}
	
	public static void exit() {

		System.out.println();
		System.out.println("-------------------------------------------------------");
		System.out.println(" Thank you for using Employee Management System");
		System.out.println(" Have a Great Day!");
		System.out.println("-------------------------------------------------------");
	}
}