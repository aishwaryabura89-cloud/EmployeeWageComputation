public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        // Creating an object
        EmployeeWage employee = new EmployeeWage();

        // Calling methods using the object
        employee.calculateMonthlyWage();

        employee.displaySummary();

        System.out.println("Thank You");
    }
}