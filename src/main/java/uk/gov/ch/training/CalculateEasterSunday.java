package uk.gov.ch.training;

public class CalculateEasterSunday {

    public int[] calculate(int year) {
        if (year < 1582 || year > 2999) {
            throw new IllegalArgumentException("Year must be between 1582 and 2999");
        }

        int a = year % 19;
        int b = year / 100;
        int c = year % 100;
        int d = b / 4;
        double e = b % 4;
        int f = (b + 8) / 25;
        int g = (b - f + 1) / 3;
        double h = (19 * a + b - d - g + 15) % 30;
        int s = c / 4;
        double k = c % 4;
        double q = (32 + 2 * e + 2 * s - h - k) % 7;
        double m = Math.floor((a + 11 * h + 22 * q) / 451);

        double magicNum = h + q - 7 * m + 114;
        int month = (int) Math.floor(magicNum / 31);
        int day = (int) (magicNum % 31) + 1;

        return new int[] {year, month, day};
    }
}
