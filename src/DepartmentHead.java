import java.util.Scanner;

// Base interface
interface Employee {
    void getDetails();
}

// Derived interface
interface Manager extends Employee {
    void getDeptDetails();
}

// Class implementing derived interface
public class DepartmentHead implements Manager {

    int empId;
    String empName;
    String deptId;
    String deptName;

    Scanner sc = new Scanner(System.in);

    // Get employee details
    public void getDetails() {
        System.out.print("Enter employee id - ");
        empId = sc.nextInt();
        sc.nextLine();   // clear buffer

        System.out.print("Enter employee name - ");
        empName = sc.nextLine();
    }

    // Get department details
    public void getDeptDetails() {
        System.out.print("Enter department id - ");
        deptId = sc.nextLine();

        System.out.print("Enter department name - ");
        deptName = sc.nextLine();
    }

    // Display all details
    void display() {
        System.out.println("\nEmployee id - " + empId);
        System.out.println("Employee name - " + empName);
        System.out.println("Department id - " + deptId);
        System.out.println("Department name - " + deptName);
    }

    public static void main(String[] args) {
        DepartmentHead h = new DepartmentHead();

        h.getDetails();
        h.getDeptDetails();
        h.display();
    }
}

