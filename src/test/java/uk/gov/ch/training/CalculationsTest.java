package uk.gov.ch.training;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CalculationsTest {

    @ParameterizedTest
    @CsvSource({"9, 3", "16, 4", "0, 0", "1, 1", "25, 5", "65536, 256"})
    public void squareRootWithPositiveInputs(double input, double expected) {
        assertEquals(expected, Calculations.squareRoot(input), 1e-9);
    }

    @Test
    public void squareRootMax() {
        assertEquals(1, Calculations.squareRoot(Double.MAX_VALUE), 1e-9);
    }

    @Test
    public void negativeNumber() {
        assertThrows(IllegalArgumentException.class, () -> Calculations.squareRoot(-1));
    }
}
