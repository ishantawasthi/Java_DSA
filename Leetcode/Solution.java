package Leetcode;

import java.security.spec.RSAOtherPrimeInfo;
import java.util.*;
public class Solution {
    public static void main(String[] args) {

        // Taking input from the user
        Scanner scanner =new Scanner(System.in);
        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();

        // Performing operations
        double sum = num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;
        double quotient = num1 / num2;

        // Displaying results
        System.out.println("Results for " + "Under25AppUsername" + ":");
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
        System.out.println("Quotient: " + quotient);

        // Displaying a motivational quote or joke
        System.out.println("Keep coding and learning!");

        scanner.close();



    }
}
