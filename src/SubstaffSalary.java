import java.util.Scanner;

// Interface with three methods
interface SalaryDetails {
    void earnings();
    void deductions();
    void bonus();
}

// Manager class implements interface but does not implement bonus()
abstract class ManagerSalary implements SalaryDetails {

    double basic;

    ManagerSalary(double basic) {
        this.basic = basic;
    }

    // earnings = basic + DA (80%) + HRA (15%)
    public void earnings() {
        double total = basic + (0.80 * basic) + (0.15 * basic);
        System.out.println("Earnings - " + (int) total);
    }

    // deduction = PF (12%)
    public void deductions() {
        double pf = 0.12 * basic;
        System.out.println("Deduction - " + (int) pf);
    }
}

// Substaff class extends Manager and implements bonus()
public class SubstaffSalary extends ManagerSalary {

    SubstaffSalary(double basic) {
        super(basic);
    }

    // bonus = 50% of basic
    public void bonus() {
        double bonus = 0.50 * basic;
        System.out.println("Bonus - " + (int) bonus);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Basic Salary - ");
        double basicSalary = sc.nextDouble();

        SubstaffSalary s = new SubstaffSalary(basicSalary);

        s.earnings();
        s.deductions();
        s.bonus();
    }
}

