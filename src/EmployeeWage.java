
public class EmployeeWage {

    // Class variables (shared constants)
    static final int WAGE_PER_HOUR = 20;
    static final int FULL_TIME = 1;
    static final int PART_TIME = 2;

    static final int FULL_DAY_HOURS = 8;
    static final int PART_TIME_HOURS = 8;

    static final int MAX_WORKING_DAYS = 20;
    static final int MAX_WORKING_HOURS = 100;

    // Instance variables
    int totalWorkingDays = 0;
    int totalWorkingHours = 0;
    int totalMonthlyWage = 0;

    // Method to calculate daily working hours
    int getWorkingHours() {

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

    // Method to calculate monthly wage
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

            int dailyWage = workingHours * WAGE_PER_HOUR;

            totalWorkingHours += workingHours;
            totalMonthlyWage += dailyWage;

            System.out.println("Working Hours: " + workingHours);
            System.out.println("Daily Wage: Rs. " + dailyWage);
        }
    }

    // Method to display final summary
    void displaySummary() {

        System.out.println("\n----- Monthly Wage Summary -----");

        System.out.println("Total Working Days: " + totalWorkingDays);
        System.out.println("Total Working Hours: " + totalWorkingHours);
        System.out.println("Total Monthly Wage: Rs. " + totalMonthlyWage);

        System.out.println("Daily Wages: " + dailyWages);
    }
}
