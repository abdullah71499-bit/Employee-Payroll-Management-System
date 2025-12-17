package oel;

import java.util.ArrayList;
import java.util.Scanner;

abstract class Employee 
{
    private String name;
    private int id;

    public Employee(String name, int id) 
    {
        this.name = name;
        this.id = id;
    }
    public String getName() 
    {
        return name;
    }
    public int getId() {
        return id;
    }
    public abstract double calculateSalary();

    public String toString() 
    {
        return "Employee [Name = " + name + ", ID = " + id +
               ", Salary = " + calculateSalary() + "]";
    }
}


class FullTimeEmployee extends Employee 
{
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) 
    {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }
    public double calculateSalary() 
    {
        return monthlySalary;
    }
}


class PartTimeEmployee extends Employee 
{
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) 
    {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }
    public double calculateSalary() 
    {
        return hoursWorked * hourlyRate;
    }
}

class PayrollSystem {

    private ArrayList<Employee> employeeList;

    public PayrollSystem() 
    {
        employeeList = new ArrayList<>();
    }

    public void addEmployee(Employee employee) 
    {
        employeeList.add(employee);
        System.out.println("Employee added successfully!");
    }
    public void removeEmployee(int id) 
    {
        Employee toRemove = null;

        for (Employee emp : employeeList) 
        {
            if (emp.getId() == id) 
            {
                toRemove = emp;
                break;
            }
        }

        if (toRemove != null) 
        {
            employeeList.remove(toRemove);
            System.out.println("Employee removed successfully!");
        } 
        else 
        {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }

    public void displayEmployees() 
    {
        if (employeeList.isEmpty()) 
        {
            System.out.println("No employees to display.");
            return;
        }

        System.out.println("\n--- Employee List ---");
        for (Employee emp : employeeList) 
        {
            System.out.println(emp);
        }
    }
}


public class PayrollManagementSystem 
{

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        PayrollSystem payroll = new PayrollSystem();

        int choice;

        do {
            System.out.println("\n===== Payroll Management System =====");
            System.out.println("1. Add Full-Time Employee");
            System.out.println("2. Add Part-Time Employee");
            System.out.println("3. Remove Employee");
            System.out.println("4. Display All Employees");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) 
            {

                case 1: 
                {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Monthly Salary: ");
                    double salary = sc.nextDouble();

                    payroll.addEmployee(new FullTimeEmployee(name, id, salary));
                    break;
                }

                case 2: 
                {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Hours Worked: ");
                    int hours = sc.nextInt();

                    System.out.print("Enter Hourly Rate: ");
                    double rate = sc.nextDouble();

                    payroll.addEmployee(new PartTimeEmployee(name, id, hours, rate));
                    break;
                }

                case 3: 
                {
                    System.out.print("Enter Employee ID to Remove: ");
                    int id = sc.nextInt();
                    payroll.removeEmployee(id);
                    break;
                }

                case 4:
                    payroll.displayEmployees();
                    break;

                case 5:
                    System.out.println("Exiting System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } 
        while (choice != 5);

        sc.close();
    }
}
