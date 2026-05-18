

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CurrencyConverter converter = new CurrencyConverter();

        System.out.println("===== CURRENCY CONVERTER =====");

        System.out.print("Enter Base Currency (Example: USD): ");
        String base = sc.nextLine().toUpperCase();

        System.out.print("Enter Target Currency (Example: INR): ");
        String target = sc.nextLine().toUpperCase();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        double convertedAmount =
                converter.convertCurrency(base, target, amount);

        if (convertedAmount != -1) {

            System.out.println("Converted Amount: "
                    + convertedAmount + " " + target);
        }

        sc.close();
    }
}