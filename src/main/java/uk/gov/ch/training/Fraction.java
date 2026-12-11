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
        int num1 = fraction.getNum();
        int den1 = fraction.getDen();

        int numX = num * den1;
        int num1X = num1 * den;

        int newNum = numX + num1X;
        int denX = den * den1;
        int greatestCommonDenominator = calculateGcd(newNum, denX);

        return reduce(newNum, denX, greatestCommonDenominator);
    }

    public Fraction multiply(Fraction fraction) {
        int newNum = num * fraction.getNum();
        int newDen = den * fraction.getDen();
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

    public int getNum() {
        return this.num;
    }

    public int getDen() {
        return this.den;
    }
}
