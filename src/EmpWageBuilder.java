public class EmpWageBuilder {

    // Company details
    private String companyName;
    private int wagePerHour;
    private int workingDays;
    private int maxWorkingHours;

    // Employee wage details
    private int totalWorkingDays;
    private int totalWorkingHours;
    private int totalWage;

    // Constructor
    public EmpWageBuilder(String companyName, int wagePerHour,
                          int workingDays, int maxWorkingHours) {

        this.companyName = companyName;
        this.wagePerHour = wagePerHour;
        this.workingDays = workingDays;
        this.maxWorkingHours = maxWorkingHours;
    }

    // Calculate employee wage
    public void calculateWage() {

        totalWorkingDays = 0;
        totalWorkingHours = 0;
        totalWage = 0;

        System.out.println("\n===== " + companyName + " =====");

        while (totalWorkingDays < workingDays
                && totalWorkingHours < maxWorkingHours) {

            totalWorkingDays++;

            System.out.println("\nDay " + totalWorkingDays);

            int dailyWorkingHours = EmployeeWage.getWorkingHours();

            int remainingHours = maxWorkingHours - totalWorkingHours;

            if (dailyWorkingHours > remainingHours) {
                dailyWorkingHours = remainingHours;
            }

            int dailyWage = EmployeeWage.calculateDailyWage(
                    dailyWorkingHours, wagePerHour);

            totalWorkingHours += dailyWorkingHours;
            totalWage += dailyWage;

            System.out.println("Working Hours: " + dailyWorkingHours);
            System.out.println("Daily Wage: Rs. " + dailyWage);
        }

        System.out.println("\n----- " + companyName + " Summary -----");
        System.out.println("Total Working Days: " + totalWorkingDays);
        System.out.println("Total Working Hours: " + totalWorkingHours);
        System.out.println("Total Wage: Rs. " + totalWage);
    }

    // Return company name
    public String getCompanyName() {
        return companyName;
    }

    // Return total wage
    public int getTotalWage() {
        return totalWage;
    }
}