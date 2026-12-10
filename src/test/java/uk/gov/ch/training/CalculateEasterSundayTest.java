package uk.gov.ch.training;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class CalculateEasterSundayTest {

    static Stream<Arguments> easterSundayTestCases() {
        return Stream.of(
                Arguments.of(2017, new int[] {2017, 4, 16}),
                Arguments.of(1973, new int[] {1973, 4, 22}),
                Arguments.of(2023, new int[] {2023, 4, 9}),
                Arguments.of(1978, new int[] {1978, 3, 26}),
                Arguments.of(2019, new int[] {2019, 4, 21}),
                Arguments.of(1789, new int[] {1789, 4, 12}),
                Arguments.of(2040, new int[] {2040, 4, 1}),
                Arguments.of(1861, new int[] {1861, 3, 31}),
                Arguments.of(1582, new int[] {1582, 4, 18}),
                Arguments.of(2999, new int[] {2999, 3, 24})
        );
    }

    @ParameterizedTest
    @MethodSource("easterSundayTestCases")
    public void testEasterSunday(int year, int[] expected) {
        // 1582
        // 2999
        CalculateEasterSunday calc = new CalculateEasterSunday();
        int[] easterSunday = calc.calculate(year);

        assertEquals(expected[0], easterSunday[0]);
        assertEquals(expected[1], easterSunday[1]);
        assertEquals(expected[2], easterSunday[2]);
    }

    @Test
    public void testYearOutOfRange() {
        CalculateEasterSunday calc = new CalculateEasterSunday();
        assertThrows(IllegalArgumentException.class, () -> calc.calculate(1581));
        assertThrows(IllegalArgumentException.class, () -> calc.calculate(3000));
    }
}
