package BMI_health_card;

import java.util.Scanner;

public class BMI_Health_Card {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter weight (kg): ");
            double weight = sc.nextDouble();
            System.out.print("Enter height (cm): ");
            double heightCm = sc.nextDouble();

            if (weight <= 0 || heightCm <= 0) {
                System.out.println("Invalid input");
            } else {
                double heightM = heightCm / 100.0;
                double bmi = weight / (heightM * heightM);

                System.out.printf("BMI: %.1f\n", bmi);

                if (bmi < 18.5) {
                    System.out.println("Underweight");
                } else if (bmi < 25) {
                    System.out.println("Normal");
                } else if (bmi < 30) {
                    System.out.println("Overweight");
                } else {
                    System.out.println("Obese");
                }
            }
            sc.close();
        }
}
