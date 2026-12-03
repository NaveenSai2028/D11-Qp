
import java.util.Scanner;

public class Q6_EmployeeOvertime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter working hours: ");
        int hours = sc.nextInt();

        int regularHours = 40;
        int regularRate = 200;
        int overtimeRate = 300;
        int totalSalary;

        if (hours <= regularHours) {
            totalSalary = hours * regularRate;
        } else {
            int overtimeHours = hours - regularHours;
            totalSalary = (regularHours * regularRate) + (overtimeHours * overtimeRate);
        }

        System.out.println("Weekly Salary: ₹" + String.format("%,d", totalSalary));
        sc.close();
    }
}
