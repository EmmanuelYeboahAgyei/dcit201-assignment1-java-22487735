// Name: EMMANUEL YEBOAH AGYEI / Student ID: 22487735 / Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "STF001", 5000),
            new HourlyEmployee("Kofi Boateng", "STF002", 30, 170),
            new CommissionEmployee("Esi Doe", "STF003", 2500, 50000, 0.05),
            new Intern("Yaw Owusu", "INT001")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for first employee: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus for first employee: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
