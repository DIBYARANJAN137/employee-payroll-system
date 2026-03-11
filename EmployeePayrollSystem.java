import java.util.ArrayList;
import java.util.Scanner;

abstract class Employee {
    private String Employee_name;
    private int Employee_Id;

    public Employee(String Employee_name, int Employee_Id) {
        this.Employee_name = Employee_name;
        this.Employee_Id = Employee_Id;
    }

    public String getName() {
        return Employee_name;
    }

    public int getId() {
        return Employee_Id;
    }

    abstract double calculateSalary();

    public String toString() {
        return getClass().getSimpleName() +
                " [Name: " + Employee_name +
                ", Id: " + Employee_Id +
                ", Salary: " + calculateSalary() +
                "]";
    }

}

class FullTimeEmployee extends Employee {
    private double monthlySalary;

    FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculateSalary() {
        return monthlySalary;
    }

}

class PartTimeEmployee extends Employee {

    private double workedHours;
    private double salaryPerHour;

    public PartTimeEmployee(String name, int id, double workedHours, double salaryPerHour) {
        super(name, id);
        this.salaryPerHour = salaryPerHour;
        this.workedHours = workedHours;
    }

    @Override
    double calculateSalary() {
        return workedHours * salaryPerHour;
    }
}

class Intern extends Employee {
    private double stipend;
    private String internshipDuration;
    private String mentorName;
    // private String designation;

    public Intern(String name, int id, double stipend, String internshipDuration, String mentorName) {
        super(name, id);
        this.stipend = stipend;
        this.internshipDuration = internshipDuration;
        this.mentorName = mentorName;
    }

    @Override
    double calculateSalary() {
        return stipend;
    }

    @Override
    public String toString() {
        return "Intern: [Name: " + getName() +
                ", Id: " + getId() +
                ", Stipend: " + stipend +
                ", Duration: " + internshipDuration +
                ", Mentor: " + mentorName +
                ", Salary: " + calculateSalary() +
                "]";
    }

}

class Manager extends Employee {
    private double baseSalary;
    private double bonous;
    private String department;

    Manager(String name, int id, double baseSalary, double bonous, String department) {
        super(name, id);
        this.baseSalary = baseSalary;
        this.bonous = bonous;
        this.department = department;

    }

    @Override
    double calculateSalary() {
        return baseSalary + bonous;
    }

    public String toString() {
        return "Manager: [Name: " + getName() +
                ", Id: " + getId() +
                ", Base Salary: " + baseSalary +
                ", bonus: " + bonous +
                ", Deprtment: " + department +
                ", Salary: " + calculateSalary() +
                "]";
    }
}

public class EmployeePayrollSystem {
    Scanner sc = new Scanner(System.in);
    ArrayList<Employee> employeeList = new ArrayList<>();

    public void menu() {
        while (true) {
            System.out.println("=== employee Payroll System ===");
            System.out.println("Choose a option from the menu");
            System.out.println("    1.Add an employee");
            System.out.println("    2.Display Enployees");
            System.out.println("    3.Remove an employee");
            System.out.println("    4.exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("=== Add an employee ===");
                    System.out.println("Enter Employee Type (fulltime / parttime/ intern/ maager):");
                    sc.nextLine();
                    String EmployeeType = sc.nextLine();

                    if (EmployeeType.equalsIgnoreCase("fulltime")) {
                        System.out.println("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.println("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter MonthlySalary:");
                        double salary = sc.nextDouble();
                        sc.nextLine();

                        System.out.println("    Here are the details of the employee you want to add:");
                        System.out.println("      Employe Name" + name);
                        System.out.println("      Employee Id:" + id);
                        System.out.println("      MonthlySalary:" + salary);
                        System.out.println("    Confirm to add:(Y|N)");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("y")) {
                            FullTimeEmployee f1 = new FullTimeEmployee(name, id, salary);
                            employeeList.add(f1);
                            System.out.println("Employee added successfully!");
                        } else {
                            System.out.println("Process Cancelled:");
                            break;
                        }

                    } else if (EmployeeType.equalsIgnoreCase("parttime")) {
                        System.out.println("Enter Name");
                        String name = sc.nextLine();
                        System.out.println("Enter ID:");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter hours Worked:");
                        double workedHours = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter Salary per hour:");
                        double salaryPerHour = sc.nextDouble();
                        sc.nextLine();

                        System.out.println("Here are the details of the employee you want to add:");
                        System.out.println("Employe Name" + name);
                        System.out.println("Employee Id:" + id);
                        System.out.println("Total working Hours Hour:" + salaryPerHour);
                        System.out.println("Salary Per Hour:" + salaryPerHour);
                        System.out.println("Confirm to add:(Y|N)");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("y")) {
                            PartTimeEmployee p1 = new PartTimeEmployee(name, id, workedHours, salaryPerHour);
                            employeeList.add(p1);
                        } else {
                            System.out.println("add canceled.");
                            break;

                        }

                    } else if (EmployeeType.equalsIgnoreCase("intern")) {
                        System.out.println("Enter Name");
                        String name = sc.nextLine();
                        System.out.println("Enter Id:");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter stipend:");
                        double stipend = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter Internship duration:");
                        String internshipDuration = sc.nextLine();
                        System.out.println("Enter mentor Name:");
                        String mentorName = sc.nextLine();

                        System.out.println("Here are the details of the employee you want to add:");
                        System.out.println("Employe Name" + name);
                        System.out.println("Employee Id:" + id);
                        System.out.println("Total stiend" + stipend);
                        System.out.println("Salary internship Duration:" + internshipDuration);
                        System.out.println("Enter the mentor Name:" + mentorName);
                        System.out.println("Confirm to add:(Y|N)");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("y")) {
                            Intern I1 = new Intern(name, id, stipend, internshipDuration, mentorName);
                            employeeList.add(I1);
                        } else {
                            System.out.println("add canceled.");
                            break;

                        }

                    } else if (EmployeeType.equalsIgnoreCase("manager")) {
                        System.out.println("Enter Employe Name");
                        String name = sc.nextLine();
                        System.out.println("Enter Employee Id:");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter base salary:");
                        double baseSalary = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter bonus:");
                        double bonus = sc.nextDouble();
                        sc.nextLine();

                        System.out.println("Enter department Name:");
                        String department = sc.nextLine();

                        System.out.println("Here are the details of the employee you want to add:");
                        System.out.println("Employe Name" + name);
                        System.out.println("Employee Id:" + id);
                        System.out.println("Total base salary:" + baseSalary);
                        System.out.println("Salary bonus:" + bonus);
                        System.out.println("Enter department Name:" + department);
                        System.out.println("Confirm to add:(Y|N)");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("y")) {
                            Manager m1 = new Manager(name, id, baseSalary, bonus, department);
                            employeeList.add(m1);
                        } else {
                            System.out.println("add canceled.");
                            break;

                        }

                    }

                    break;

                case 2:
                    System.out.println("=== Display Enployees ===");
                    if (employeeList.isEmpty()) {
                        System.out.println("No employee Found.");
                    } else {
                        System.out.println("Here are the details of the employee.");
                        for (Employee employee : employeeList) {
                            System.out.println(employee);
                        }
                    }

                    break;

                case 3:
                    System.out.println("=== Remove an employee ===");
                    System.out.println("Enter the id of the Employee:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    Employee employeeToBeRemoved = null;
                    for (Employee emp : employeeList) {
                        if (emp.getId() == id) {
                            employeeToBeRemoved = emp;
                            break;
                        }
                    }

                    if (employeeToBeRemoved != null) {
                        System.out.println("details of the employee to be removed:");
                        System.out.println(employeeToBeRemoved);
                        System.out.println("Confirm to remove:(Y|N)");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("y")) {

                            employeeList.remove(employeeToBeRemoved);
                            System.out.println("Employee with the id " + id + "removed successfully");
                        } else {
                            System.out.println("removal canceled");
                            break;
                        }

                    } else {
                        System.out.println("The entered id is wrong or Employee with tihs id Not exists ");
                    }

                    break;

                case 4:
                    System.out.println("Thank you for using Employee PayRole system.");
                    return;

                default:
                    break;

            }

        }

    }

}

class Main {
    public static void main(String[] args) {
        EmployeePayrollSystem eps = new EmployeePayrollSystem();

        eps.menu();

    }
}