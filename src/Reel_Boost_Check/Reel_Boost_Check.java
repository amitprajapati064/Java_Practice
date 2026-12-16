package Reel_Boost_Check;

import java.util.Scanner;

public class Reel_Boost_Check {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of Followers: ");
        if(!sc.hasNextInt()){
            System.out.println("Invalid Input!!! Try Again");
            return;
        }
        int followers = sc.nextInt();

        System.out.print("Enter the number of Views: ");
        if(!sc.hasNextInt()){
            System.out.println("Invalid Input!!! Try Again");
            return;
        }
        int views = sc.nextInt();

        System.out.print("Enter the number of Likes: ");
        if(!sc.hasNextInt()){
            System.out.println("Invalid Input!!! Try Again");
            return;
        }
        int likes = sc.nextInt();

        System.out.print("Enter the number of Shares: ");
        if(!sc.hasNextInt()){
            System.out.println("Invalid Input!!! Try Again");
            return;
        }
        int shares = sc.nextInt();

        // Validation
        if (followers < 0 || views <= 0 || likes < 0 || shares < 0) {
            System.out.println("Invalid Input");
            return;
        }
        // logic
        double ratio = (double) likes / views;

        if (followers >= 1000 && (ratio >= 0.1 || shares >= 50)) {
            System.out.println("Creators deserve a boost");
            System.out.printf("Likes/Views: %.2f%%%n", ratio * 100);
        } else {
            System.out.println("Hard Luck!!!");
            System.out.printf("Likes/Views: %.2f%%%n", ratio * 100);
        }
        sc.close();
    }
}