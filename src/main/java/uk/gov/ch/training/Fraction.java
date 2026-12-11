package uk.gov.ch.training;

public final class Fraction {

    private final double value;
    private final int num;
    private final int den;
    private final int gcd;

    public Fraction() {
        this(1, 1);
    }

    public Fraction(int num) {
        this(num, 1);
    }

    public Fraction(int num, int den) {
        if (den == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }

        this.num = num;
        this.den = den;
        this.value = (double)num / den;
        this.gcd = calculateGcd(this.num, this.den);
    }

    /*public Fraction(double decimalNumber) {
        // Add implementation
    }*/

    private static int calculateGcd(int a, int b) {
        return b == 0 ? Math.abs(a) : calculateGcd(b, a % b);
    }

    public Fraction add(Fraction fraction) {
        int numX = num * fraction.den;
        int num1X = fraction.num * den;

        int newNum = numX + num1X;
        int newDen = den * fraction.den;
        int greatestCommonDenominator = calculateGcd(newNum, newDen);

        return reduce(newNum, newDen, greatestCommonDenominator);
    }

    public Fraction subtract(Fraction fraction) {
        int numX = num * fraction.den;
        int num1X = fraction.num * den;

        int newNum = numX - num1X;
        int newDen = den * fraction.den;
        int greatestCommonDenominator = calculateGcd(newNum, newDen);

        return reduce(newNum, newDen, greatestCommonDenominator);
    }

    public Fraction multiply(Fraction fraction) {
        int newNum = num * fraction.num;
        int newDen = den * fraction.den;
        int greatestCommonDenominator = calculateGcd(newNum, newDen);

        return reduce(newNum, newDen, greatestCommonDenominator);
    }

    public Fraction divide(Fraction fraction) {
        int newNum = num * fraction.den;
        int newDen = den * fraction.num;
        int greatestCommonDenominator = calculateGcd(newNum, newDen);

        return reduce(newNum, newDen, greatestCommonDenominator);
    }

    private Fraction reduce(int newNum, int newDen, int gcd) {
        newNum = newNum / gcd;
        newDen = newDen / gcd;

        return new Fraction(newNum, newDen);
    }

    public Fraction reduce() {
        return reduce(num, den, gcd);
    }

    public String describe() {
        return num + "/" + den;
    }

    public double toDouble() {
        return value;
    }
}
