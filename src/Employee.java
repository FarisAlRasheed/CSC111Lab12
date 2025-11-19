import java.util.Scanner;

public class Employee {
	private String fName;
	private String lName;
	private double monthlySalary;
	public static int employeeCount;
	
	public Employee(){
		fName = "";
		lName = "";
		monthlySalary = 0.0;
		employeeCount++;
	}
	
	public Employee(String fName, String lName, double monthlySalary){
		this.fName = fName;
		this.lName = lName;
		this.monthlySalary = monthlySalary;
		employeeCount++;
	}
	
	public void readData(){
		Scanner in = new Scanner(System.in);
		
		System.out.print("Enter First Name: ");
		fName = in.next();
		System.out.print("Enter Last Name: ");
		lName = in.next();
		System.out.print("Enter Salary: ");
		monthlySalary = in.nextDouble();
		
		in.close();
	}
	
	public String toString(){
		return "======================\n" + "Employee " + fName + " " + lName + ", Salary: " + monthlySalary + "\nEmployee Count: " + employeeCount +"\n=============================";
	}
}
