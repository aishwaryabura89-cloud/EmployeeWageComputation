public interface IComputeEmpWage {

    void addCompany(String companyName, int wagePerHour,
                    int workingDays, int maxWorkingHours);

    void calculateWage();

    int getTotalWage(String companyName);
}
