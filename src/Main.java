public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        // UC9: Create wage builders for different companies

        EmpWageBuilder companyA =
                new EmpWageBuilder("Company A", 20, 20, 100);

        EmpWageBuilder companyB =
                new EmpWageBuilder("Company B", 25, 24, 120);

        // Calculate wages for each company
        companyA.calculateWage();
        companyB.calculateWage();

        // Display total wages
        System.out.println("\n===== Final Wage Details =====");

        System.out.println(companyA.getCompanyName()
                + " Total Wage: Rs. " + companyA.getTotalWage());

        System.out.println(companyB.getCompanyName()
                + " Total Wage: Rs. " + companyB.getTotalWage());

        System.out.println("\nThank You");
    }
}