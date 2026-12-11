package uk.gov.ch.training;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class FractionTests {

    @Test
    public void emptyConstructor_GeneratesDefaultFraction() {
        Fraction fraction = new Fraction();
        assertEquals("1/1", fraction.describe());
        assertEquals(1.0, fraction.toDouble());
    }

    @Test
    public void constructorWithNumerator_GeneratesCorrectFraction() {
        Fraction fraction = new Fraction(4);
        assertEquals("4/1", fraction.describe());
        assertEquals(4.0, fraction.toDouble());
    }

    @Test
    public void constructorWithNumeratorAndDenominator_GeneratesCorrectFraction() {
        Fraction fraction = new Fraction(1, 5);
        assertEquals("1/5", fraction.describe());
        assertEquals(0.2, fraction.toDouble());
    }

    @Test
    public void fractionAddition() {
        Fraction fraction1 = new Fraction(1, 6);
        Fraction fraction2 = new Fraction(1,3);
        Fraction expected = new Fraction(1, 2);
        assertEquals(expected.describe(), fraction1.add(fraction2).describe());
        assertEquals(expected.toDouble(), fraction1.add(fraction2).toDouble());
    }

    @Test
    public void fractionSubtraction() {
        Fraction fraction1 = new Fraction(1, 3);
        Fraction fraction2 = new Fraction(1,6);
        Fraction expected = new Fraction(1, 6);
        assertEquals(expected.describe(), fraction1.subtract(fraction2).describe());
        assertEquals(expected.toDouble(), fraction1.subtract(fraction2).toDouble());
    }

    @Test
    public void fractionMultiplication() {
        Fraction fraction1 = new Fraction(1, 2);
        Fraction fraction2 = new Fraction(2, 8);
        Fraction expected = new Fraction(1, 8);
        assertEquals(expected.describe(), fraction1.multiply(fraction2).describe());
        assertEquals(expected.toDouble(), fraction1.multiply(fraction2).toDouble());
    }

    @Test
    public void fractionDivision() {
        Fraction fraction1 = new Fraction(1, 2);
        Fraction fraction2 = new Fraction(2, 8);
        Fraction expected = new Fraction(2, 1);
        assertEquals(expected.describe(), fraction1.divide(fraction2).describe());
        assertEquals(expected.toDouble(), fraction1.divide(fraction2).toDouble());
    }

    @Test
    public void reduceFraction() {
        Fraction fraction = new Fraction(15,45);
        Fraction expected = new Fraction(1,3);
        assertEquals(expected.describe(), fraction.reduce().describe());
        assertEquals(expected.toDouble(), fraction.reduce().toDouble());
    }

    @Test
    public void zeroDenominator_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Fraction(1, 0));
    }
}
