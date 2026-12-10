package uk.gov.ch.training;

import java.util.Scanner;

public class Hello {

    public static void main(String[] args) {
        boolean validYear = false;
        boolean tryAgain = true;

        do {
            int yearInt = 0;
            Scanner scanner = new Scanner(System.in);
            validYear = false;

            do {
                System.out.print("Enter a year between 1582 and 2999: ");
                String year = scanner.nextLine();
                try {
                    yearInt = Integer.parseInt(year);
                    if (yearInt >= 1582 && yearInt <= 2999) {
                        validYear = true;
                    } else {
                        System.out.println("Year out of range. Please enter a valid year.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid year.");
                }

            } while (!validYear);

            CalculateEasterSunday calc = new CalculateEasterSunday();
            int[] easterSundaySDate = calc.calculate(yearInt);
            int easterSundayYear = easterSundaySDate[0];
            int easterSundayMonth = easterSundaySDate[1];
            int easterSundayDay = easterSundaySDate[2];


            String message = String.format("Easter Sunday For %s is on %s/%s/%s", yearInt, easterSundayDay, easterSundayMonth, easterSundayYear);
            System.out.println(message);

            System.out.print("Do you want to try again? ");
            String response = scanner.nextLine();

            if (response.equalsIgnoreCase("N")) {
                tryAgain = false;
            }

        } while (tryAgain);

    }
}
