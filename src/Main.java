public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        // UC10: One builder manages multiple companies
        EmpWageBuilder builder = new EmpWageBuilder();

        // Add companies
        builder.addCompany("Company A", 20, 20, 100);
        builder.addCompany("Company B", 25, 24, 120);
        builder.addCompany("Company C", 30, 22, 110);

        // Calculate wages for all companies
        builder.calculateWage();

        System.out.println("\nThank You");
    }
}