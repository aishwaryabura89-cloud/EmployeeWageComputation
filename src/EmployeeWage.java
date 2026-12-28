
import java.util.ArrayList;

public class EmployeeWage {

    // Class variables
    static final int WAGE_PER_HOUR = 20;
    static final int FULL_TIME = 1;
    static final int PART_TIME = 2;

    static final int FULL_DAY_HOURS = 8;
    static final int PART_TIME_HOURS = 4;

    static final int MAX_WORKING_DAYS = 20;
    static final int MAX_WORKING_HOURS = 100;

    // Instance variables
    int totalWorkingDays = 0;
    int totalWorkingHours = 0;
    int totalMonthlyWage = 0;

    // Collection to store daily wages
    ArrayList<Integer> dailyWages = new ArrayList<>();

    // UC7: Calculate daily wage using class variable
    static int calculateDailyWage(int workingHours) {
        return workingHours * WAGE_PER_HOUR;
    }

    // UC8: Calculate daily wage using company-specific parameters
    static int calculateDailyWage(int workingHours, int wagePerHour) {
        return workingHours * wagePerHour;
    }

    // Calculate daily working hours
    static int getWorkingHours() {

        int attendance = (int) (Math.random() * 2);

        if (attendance == 0) {
            System.out.println("Employee is Absent");
            return 0;
        }

        System.out.println("Employee is Present");

        int employeeType = (int) (Math.random() * 2) + 1;

        switch (employeeType) {

            case FULL_TIME:
                System.out.println("Employee Type: Full Time");
                return FULL_DAY_HOURS;

            case PART_TIME:
                System.out.println("Employee Type: Part Time");
                return PART_TIME_HOURS;

            default:
                return 0;
        }
    }

    // UC1-UC7: Calculate monthly wage
    void calculateMonthlyWage() {

        while (totalWorkingDays < MAX_WORKING_DAYS
                && totalWorkingHours < MAX_WORKING_HOURS) {

            totalWorkingDays++;

            System.out.println("\nDay " + totalWorkingDays);

            int workingHours = getWorkingHours();

            int remainingHours =
                    MAX_WORKING_HOURS - totalWorkingHours;

            if (workingHours > remainingHours) {
                workingHours = remainingHours;
            }

            int dailyWage =
                    EmployeeWage.calculateDailyWage(workingHours);

            totalWorkingHours += workingHours;
            totalMonthlyWage += dailyWage;

            dailyWages.add(dailyWage);

            System.out.println("Working Hours: " + workingHours);
            System.out.println("Daily Wage: Rs. " + dailyWage);
        }
    }

    // Display monthly wage summary
    void displaySummary() {

        System.out.println("\n----- Monthly Wage Summary -----");

        System.out.println("Total Working Days: " + totalWorkingDays);
        System.out.println("Total Working Hours: " + totalWorkingHours);
        System.out.println("Total Monthly Wage: Rs. " + totalMonthlyWage);

        System.out.println("Daily Wages: " + dailyWages);
    }

    // UC8: Calculate employee wage for multiple companies
    static int calculateEmployeeWage(
            String companyName,
            int wagePerHour,
            int workingDays,
            int maxWorkingHours) {

        int totalWorkingDays = 0;
        int totalWorkingHours = 0;
        int totalWage = 0;

        System.out.println("\n===== " + companyName + " =====");

        while (totalWorkingDays < workingDays
                && totalWorkingHours < maxWorkingHours) {

            totalWorkingDays++;

            System.out.println("\nDay " + totalWorkingDays);

            int dailyWorkingHours = getWorkingHours();

            int remainingHours = maxWorkingHours - totalWorkingHours;

            if (dailyWorkingHours > remainingHours) {
                dailyWorkingHours = remainingHours;
            }

            int dailyWage = calculateDailyWage(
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

        return totalWage;
    }
}
