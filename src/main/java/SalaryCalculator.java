public class SalaryCalculator { // Rename SalaryCalculator to Main if needed

    public static void main(String[] args) {


        boolean taxYearEnded = true;


        // Salesperson 1

        double salary1 = calculateSalary(

                20000,   // base salary
                1000,   // number of sales
                3.0,    // commission rate
                1000,   // bonus
                taxYearEnded

        );

        System.out.println("Salesperson 1 total salary: " + salary1);


        // Salesperson 2

        double salary2 = calculateSalary(

                25000,
                300,
                2.0,
                1000,
                taxYearEnded

        );

        System.out.println("Salesperson 2 total salary: " + salary2);

    }


    // ----------------------------------------------------

    // Salary calculation method (using IF / ELSE structure)

    // ----------------------------------------------------


    public static double calculateSalary(

            double baseSalary,
            int numberOfSales,
            double commissionRate,
            double bonus,
            boolean taxYearEnded

    ) {

        double totalSalary;

        // If the tax year has NOT ended

        if (!taxYearEnded) {
            totalSalary = 0;
        }

        // Otherwise, calculate normally

        else {
            totalSalary = baseSalary + (numberOfSales * commissionRate);
            if (numberOfSales > 500) {
                totalSalary += bonus;
            }
        }

        return totalSalary;
    }

} 