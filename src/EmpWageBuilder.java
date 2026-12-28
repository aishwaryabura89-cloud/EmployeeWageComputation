
import java.util.ArrayList;

public class EmpWageBuilder implements IComputeEmpWage {

    private ArrayList<CompanyEmpWage> companyList;

    // Constructor
    public EmpWageBuilder() {
        companyList = new ArrayList<>();
    }

    // Add a company
    @Override
    public void addCompany(String companyName, int wagePerHour,
                           int workingDays, int maxWorkingHours) {

        CompanyEmpWage company = new CompanyEmpWage(
                companyName, wagePerHour,
                workingDays, maxWorkingHours);

        companyList.add(company);

        System.out.println(companyName + " added successfully!");
    }

    // Calculate wage for all companies
    @Override
    public void calculateWage() {

        for (CompanyEmpWage company : companyList) {

            company.totalWorkingDays = 0;
            company.totalWorkingHours = 0;
            company.totalWage = 0;

            company.dailyWages.clear();

            System.out.println("\n===== " + company.companyName + " =====");

            while (company.totalWorkingDays < company.workingDays
                    && company.totalWorkingHours < company.maxWorkingHours) {

                company.totalWorkingDays++;

                System.out.println("\nDay " + company.totalWorkingDays);

                int dailyWorkingHours = EmployeeWage.getWorkingHours();

                int remainingHours =
                        company.maxWorkingHours - company.totalWorkingHours;

                if (dailyWorkingHours > remainingHours) {
                    dailyWorkingHours = remainingHours;
                }

                int dailyWage = EmployeeWage.calculateDailyWage(
                        dailyWorkingHours, company.wagePerHour);

                company.totalWorkingHours += dailyWorkingHours;
                company.totalWage += dailyWage;

                // UC12: Store daily wage
                company.dailyWages.add(dailyWage);

                System.out.println("Working Hours: " + dailyWorkingHours);
                System.out.println("Daily Wage: Rs. " + dailyWage);
            }

            company.displayWage();
        }
    }

    // UC13: Get total wage by company name
    @Override
    public int getTotalWage(String companyName) {

        for (CompanyEmpWage company : companyList) {

            if (company.companyName.equals(companyName)) {
                return company.totalWage;
            }
        }

        return -1;
    }
}
