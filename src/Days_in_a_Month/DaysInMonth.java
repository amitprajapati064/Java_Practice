package Days_in_a_Month;

import java.util.Scanner;

public class DaysInMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();
        System.out.print("Enter year: ");
        int year = sc.nextInt();
        if (month < 1 || month > 12 || year < 1) {
            System.out.println("Invalid input");
            return;
        }

        // Leap year using logical operators only
        // Divisible by 400 OR (divisible by 4 AND NOT divisible by 100)
        boolean isLeap = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);

        int days;
        if (month == 2) {
            days = isLeap ? 29 : 28;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            days = 30;
        } else {
            days = 31;
        }

        System.out.println("Month " + month + " Year " + year + " has " + days + " days");
    }

}
