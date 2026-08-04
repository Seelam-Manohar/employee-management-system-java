package service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Employee;
import util.InputValidator;
import util.MessageUtil;

public class EmployeeService {

	private static final String FILE_NAME = "employees.txt";

	private final List<Employee> employees = new ArrayList<>();
	private final Scanner sc = new Scanner(System.in);

	// Constructor
	public EmployeeService() {
		loadEmployeesFromFile();
	}

	// ========================= ADD EMPLOYEE =========================

	public void addEmployee() {

		System.out.println("\n----------- Add Employee -----------");

		int id;

		while (true) {

			id = InputValidator.readInt(sc, "Enter Employee ID : ");

			if (id <= 0) {
				MessageUtil.error("Employee ID must be greater than 0.");
				continue;
			}

			boolean duplicate = false;

			for (Employee employee : employees) {

				if (employee.getId() == id) {
					duplicate = true;
					break;
				}
			}

			if (duplicate) {
				MessageUtil.error("Employee ID already exists.");
				continue;
			}

			break;
		}

		String name = InputValidator.readName(sc, "Enter Employee Name : ");

		String department = InputValidator.readName(sc, "Enter Department : ");

		double salary;

		while (true) {

			salary = InputValidator.readDouble(sc, "Enter Salary : ");

			if (salary <= 0) {
				MessageUtil.error("Salary must be greater than 0.");
				continue;
			}

			break;
		}

		Employee employee = new Employee(id, name, department, salary);

		employees.add(employee);

		saveAllEmployeesToFile();

		MessageUtil.success("Employee Added Successfully.");
	}

	// ========================= VIEW EMPLOYEES =========================

	public void viewEmployees() {

		if (employees.isEmpty()) {
			MessageUtil.warning("No Employees Found.");
			return;
		}

		displayEmployeeTable();
	}

	// ========================= SEARCH EMPLOYEE =========================

	public void searchEmployee() {

		if (employees.isEmpty()) {

			MessageUtil.warning("No Employees Found.");
			return;
		}

		int id = InputValidator.readInt(sc, "\nEnter Employee ID to Search : ");

		for (Employee employee : employees) {

			if (employee.getId() == id) {

				MessageUtil.success("Employee Found.");
				displayEmployee(employee);
				return;
			}
		}

		MessageUtil.error("Employee Not Found.");
	}

	// ========================= UPDATE EMPLOYEE =========================

	public void updateEmployee() {

		if (employees.isEmpty()) {

			MessageUtil.warning("No Employees Found.");
			return;
		}

		int id = InputValidator.readInt(sc, "\nEnter Employee ID to Update : ");

		for (Employee employee : employees) {

			if (employee.getId() == id) {

				String name = InputValidator.readName(sc, "Enter New Name : ");

				String department = InputValidator.readName(sc, "Enter New Department : ");

				double salary;

				while (true) {

					salary = InputValidator.readDouble(sc, "Enter New Salary : ");

					if (salary <= 0) {

						MessageUtil.error("Salary must be greater than 0.");
						continue;
					}

					break;
				}

				employee.setName(name);
				employee.setDepartment(department);
				employee.setSalary(salary);

				saveAllEmployeesToFile();

				MessageUtil.success("Employee Updated Successfully.");

				return;
			}
		}

		MessageUtil.error("Employee Not Found.");
	}

	// ========================= DELETE EMPLOYEE =========================

	public void deleteEmployee() {

		if (employees.isEmpty()) {

			MessageUtil.warning("No Employees Found.");
			return;
		}

		int id = InputValidator.readInt(sc, "\nEnter Employee ID to Delete : ");

		for (int i = 0; i < employees.size(); i++) {

			if (employees.get(i).getId() == id) {

				employees.remove(i);

				saveAllEmployeesToFile();

				MessageUtil.success("Employee Deleted Successfully.");

				return;
			}
		}

		MessageUtil.error("Employee Not Found.");
	}
	// ========================= LOAD EMPLOYEES FROM FILE =========================

	private void loadEmployeesFromFile() {

		try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

			String line;

			while ((line = reader.readLine()) != null) {

				String[] data = line.split(",");

				int id = Integer.parseInt(data[0]);
				String name = data[1];
				String department = data[2];
				double salary = Double.parseDouble(data[3]);

				employees.add(new Employee(id, name, department, salary));
			}

		} catch (IOException e) {

			MessageUtil.warning("employees.txt not found. Starting with an empty employee list.");
		}
	}

	// ========================= SORT BY NAME =========================

	public void sortByName() {

		if (employees.isEmpty()) {
			MessageUtil.warning("No Employees Found.");
			return;
		}

		employees.sort((e1, e2) ->
				e1.getName().compareToIgnoreCase(e2.getName()));

		MessageUtil.info("Employees Sorted By Name");

		displayEmployeeTable();
	}

	// ========================= SORT BY SALARY =========================

	public void sortBySalary() {

		if (employees.isEmpty()) {
			MessageUtil.warning("No Employees Found.");
			return;
		}

		employees.sort((e1, e2) ->
				Double.compare(e1.getSalary(), e2.getSalary()));

		MessageUtil.info("Employees Sorted By Salary");

		displayEmployeeTable();
	}

	// ========================= SEARCH BY DEPARTMENT =========================

	public void searchByDepartment() {

		if (employees.isEmpty()) {

			MessageUtil.warning("No Employees Found.");
			return;
		}

		String department = InputValidator.readName(sc, "\nEnter Department : ");

		boolean found = false;

		System.out.println("\n=========== Employees in " + department + " Department ===========");

		for (Employee employee : employees) {

			if (employee.getDepartment().equalsIgnoreCase(department)) {

				displayEmployee(employee);
				found = true;
			}
		}

		if (!found) {

			MessageUtil.error("No Employee Found in this Department.");
		}
	}

	// ========================= COUNT EMPLOYEES =========================

	public void countEmployees() {

		MessageUtil.info("Total Employees : " + employees.size());
	}

	// ========================= HIGHEST SALARY EMPLOYEE =========================

	public void highestSalaryEmployee() {

		if (employees.isEmpty()) {

			MessageUtil.warning("No Employees Found.");
			return;
		}

		Employee highest = employees.get(0);

		for (Employee employee : employees) {

			if (employee.getSalary() > highest.getSalary()) {

				highest = employee;
			}
		}

		MessageUtil.info("Highest Salary Employee");

		displayEmployee(highest);
	}

	// ========================= LOWEST SALARY EMPLOYEE =========================

	public void lowestSalaryEmployee() {

		if (employees.isEmpty()) {

			MessageUtil.warning("No Employees Found.");
			return;
		}

		Employee lowest = employees.get(0);

		for (Employee employee : employees) {

			if (employee.getSalary() < lowest.getSalary()) {

				lowest = employee;
			}
		}

		MessageUtil.info("Lowest Salary Employee");

		displayEmployee(lowest);
	}

	// ========================= SAVE TO FILE =========================

	private void saveAllEmployeesToFile() {

		try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

			for (Employee employee : employees) {

				writer.write(employee.getId() + "," + employee.getName() + "," + employee.getDepartment() + ","
						+ employee.getSalary());

				writer.newLine();
			}

		} catch (IOException e) {

			MessageUtil.error("Error while saving employees.");
		}
	}

	// ========================= DISPLAY EMPLOYEE =========================

	private void displayEmployee(Employee employee) {

		System.out.println("\n==================================================");
		System.out.println("                EMPLOYEE DETAILS");
		System.out.println("==================================================");
		System.out.println("Employee ID      : " + employee.getId());
		System.out.println("Employee Name    : " + employee.getName());
		System.out.println("Department       : " + employee.getDepartment());
		System.out.printf("Salary           : ₹%.2f%n", employee.getSalary());
		System.out.println("==================================================");
	}
	// Display Employees in Table Format
	private void displayEmployeeTable() {

		System.out.println("\n=================================================================================================");
		System.out.printf("| %-5s | %-20s | %-20s | %-15s |\n",
				"ID", "NAME", "DEPARTMENT", "SALARY");
		System.out.println("=================================================================================================");

		for (Employee employee : employees) {

			System.out.printf("| %-5d | %-20s | %-20s | ₹%-14.2f |\n",
					employee.getId(),
					employee.getName(),
					employee.getDepartment(),
					employee.getSalary());
		}

		System.out.println("=================================================================================================");
	}

}