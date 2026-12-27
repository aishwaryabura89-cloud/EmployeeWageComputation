
public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        // UC1-UC7: Employee wage computation
        EmployeeWage employee = new EmployeeWage();

        employee.calculateMonthlyWage();

        employee.displaySummary();

        // UC8: Calculate wages for multiple companies

        EmployeeWage.calculateEmployeeWage(
                "Company A", 20, 20, 100);

        EmployeeWage.calculateEmployeeWage(
                "Company B", 25, 24, 120);

        System.out.println("\nThank You");
    }
}
