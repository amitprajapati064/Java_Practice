package CabFareEstimator;

import java.util.Scanner;

public class CabFareEstimator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of Kilometers: ");
        if(!sc.hasNextInt()){
            System.out.println("Invalid Input!!! Try Again");
            return;
        }
        int km = sc.nextInt();

        System.out.print("Enter the Hour (0-23): ");
        if(!sc.hasNextInt()){
            System.out.println("Invalid Input!!! Try Again");
            return;
        }
        int hour = sc.nextInt();


        if(km < 0 || hour < 0 || hour > 23){
            System.out.println("Invalid Input");
            return;
        }

        boolean isNight = (hour >= 22 || hour < 5);
        double baseFare = 50;
        int extraKm = (km <= 2) ? 0 : (km - 2);
        double extraFare = extraKm * 12;
        double totalBeforeSurcharge = baseFare + extraFare;
        double surcharge = isNight ? totalBeforeSurcharge * 0.20 : 0;
        double fare = totalBeforeSurcharge + surcharge;

        System.out.println("--- Itemised Fare ---");
        System.out.printf("Base Fare (first 2 km): %.2f%n", baseFare);
        System.out.printf("Extra Km (%d km x 12): %.2f%n", extraKm, extraFare);
        System.out.printf("Night Surcharge (20%%): %.2f%n", surcharge);
        System.out.printf("Total Fare: %.2f%n", fare);

        sc.close();
    }
}