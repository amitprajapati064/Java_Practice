package Stadium_Ticket_Price;

import java.util.Scanner;

public class StadiumTicketPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter stand (A/B/C): ");
        char stand = sc.next().toUpperCase().charAt(0);
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Is member? (true/false): ");
        boolean isMember = sc.nextBoolean();

        double price;

        // 1. Check stand FIRST - if stand is invalid, we cannot calculate price
        if (stand == 'A') {
            price = 500;
        } else if (stand == 'B') {
            price = 300;
        } else if (stand == 'C') {
            price = 150;
        } else {
            System.out.println("Invalid stand");
            return;
        }

        // 2. Then check age - children get half price
        if (age < 12) {
            price = price / 2;
        }

        // 3. Then check member - 10% discount at last, so it applies on discounted price also
        if (isMember) {
            price = price * 0.9;
        }

        System.out.println("Ticket Price: Rs." + price);
    }
}