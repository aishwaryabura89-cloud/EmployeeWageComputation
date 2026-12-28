public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        // UC11: Interface approach
        EmpWageBuilder builder = new EmpWageBuilder();

        // Add companies
        builder.addCompany("Company A", 20, 20, 100);
        builder.addCompany("Company B", 25, 24, 120);
        builder.addCompany("Company C", 30, 22, 110);

        // Calculate wages
        builder.calculateWage();

        // Display total wage by company
        System.out.println("\nCompany A Total Wage: Rs. "
                + builder.getTotalWage("Company A"));

        System.out.println("Company B Total Wage: Rs. "
                + builder.getTotalWage("Company B"));

        System.out.println("Company C Total Wage: Rs. "
                + builder.getTotalWage("Company C"));

        System.out.println("\nThank You");
    }
}