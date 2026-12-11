package uk.gov.ch.training;

public final class Fraction {

    private double value;
    private int num;
    private int den;
    private int gcd;

    public Fraction() {
        this(1, 1);
    }

    public Fraction(int num) {
        this(num, 1);
    }

    public Fraction(int num, int den) {
        this.num = num;
        this.den = den;
        this.value = (double) num / den;
        this.gcd = calculateGcd(this.num, this.den);
    }

    public Fraction(double decimalNumber) {
        // Add implementation
    }

    public static int calculateGcd(int a, int b) {
        while (b != 0) {
            int remainder = b;
            b = a % b;
            a = remainder;
        }

        return Math.abs(a);
    }

    public Fraction add(Fraction fraction) {
        int num1 = fraction.getNum();
        int den1 = fraction.getDen();

        int numX = num * den1;
        int num1X = num1 * den;

        int newNum = numX + num1X;
        int denX = den * den1;

        int greatestCommonDenominator = calculateGcd(newNum, denX);
        newNum = newNum / greatestCommonDenominator;
        denX = denX / greatestCommonDenominator;

        return new Fraction(newNum, denX);
    }

    private int[] reduce(int a, int b) {
        int greatestCommonDenominator = calculateGcd(a, b);
        a = a / greatestCommonDenominator;
        b = b / greatestCommonDenominator;

        return new int[] {a, b};
    }

    public String describe() {
        return num + "/" + den;
    }

    public double toDouble() {
        return value;
    }

    public int getNum() {
        return this.num;
    }

    public int getDen() {
        return this.den;
    }
}
