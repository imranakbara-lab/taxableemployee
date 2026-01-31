package Emptax;

import java.util.Scanner;

public interface Taxable {
	
	double salestax = 0.07;
	double incometax = 0.105;
	void calctax();

}

class Employee implements Taxable {
	
	int empid;
	String name;
	double salary;
	
	Employee(int empid, String name, double salary){
		
		this.empid = empid;
		this.name = name;
		this.salary = salary;
		
	}
	
	public void calctax() {
		double yearsalary = salary * 12;
		double tax = yearsalary*incometax;
		
		System.out.println("\n--- EMPLOYEE TAX DETAILS---");
		System.out.println("Employee ID   :" +empid);
		System.out.println("Name          :" +name);
		System.out.println("Yearly Salary :" +yearsalary);
		System.out.println("Income Tax    :" +tax);
			
	}
	}

class Product implements Taxable {
	
	  int pid;
	  double price;
	  int quantity;
	  
	  Product (int pid, double price, int quantity) {
	 
		  this.pid = pid;
		  this.price = price;
		  this.quantity = quantity;
	  
	  }
	
	  public void calctax() {
		  
		  double tax = price * salestax;
		  
		  System.out.println("\n---Product Tax Details---");
		  System.out.println("Product ID  :" + pid);
		  System.out.println("Unit Price  :" + price);
		  System.out.println("Sales Tax   :" + tax);
		  
	  }
}

public class Drivermain {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter Employee ID:");
		int empid=sc.nextInt();
		
		System.out.println("Enter Empoloyee Name :");
		String name = sc.nextLine();
		
		System.out.println("Enter Monthly Salary : ");
		double salary = sc.nextDouble();
		
		Employee emp = new Employee (empid, name, salary);
		emp.calctax();
		
		
		 System.out.print("\n Enter The Product ID");
		 int pid = sc.nextInt();
		 
		 System.out.print("Enter The Prodect Price");
		 int price = sc.nextInt();
		 
		 System.out.print("Enter The Product Quantity");
		 int quantity = sc.nextInt();
		 
		 Product pro = new Product(pid,price,quantity);
		 pro.calctax();
		 
		 sc.close();
		
		
	}
	
}

