import java.util.ArrayList;

public class CompanyEmpWage {

    // Company details
    String companyName;
    int wagePerHour;
    int workingDays;
    int maxWorkingHours;

    // Employee wage results
    int totalWorkingDays;
    int totalWorkingHours;
    int totalWage;

    // UC12: Store daily wages using ArrayList
    ArrayList<Integer> dailyWages;

    // Constructor
    public CompanyEmpWage(String companyName, int wagePerHour,
                          int workingDays, int maxWorkingHours) {

        this.companyName = companyName;
        this.wagePerHour = wagePerHour;
        this.workingDays = workingDays;
        this.maxWorkingHours = maxWorkingHours;

        dailyWages = new ArrayList<>();
    }

    // Display company wage summary
    public void displayWage() {

        System.out.println("\n----- " + companyName + " Summary -----");
        System.out.println("Total Working Days: " + totalWorkingDays);
        System.out.println("Total Working Hours: " + totalWorkingHours);
        System.out.println("Daily Wages: " + dailyWages);
        System.out.println("Total Wage: Rs. " + totalWage);
    }
}