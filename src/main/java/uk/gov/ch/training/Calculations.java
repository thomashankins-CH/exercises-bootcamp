package uk.gov.ch.training;

public class Calculations {


    public static double squareRoot(double number) {
        if (number < 0) {
            throw new IllegalArgumentException("Must provide a positive number");
        }

        if (number == 0 || number == 1) {
            return number;
        }

        double est = 1.0;

        while (true) {
            est = (est + number / est) / 2;
            System.out.println(est);
            if (Math.abs(number - est * est) / 2 < 1e-10) {
                return est;
            }
        }
    }
}
