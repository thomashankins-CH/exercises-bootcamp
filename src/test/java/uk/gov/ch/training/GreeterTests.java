package uk.gov.ch.training;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class GreeterTests {

    private Greeter greeter = new Greeter();

    @Test
    public void greeterGreetsPersonByName() {
        assertEquals("Hello, Ada!", greeter.greet("Ada"));
    }

    @Test
    public void greeterThrowsExceptionForNull() {
        assertThrows(IllegalArgumentException.class, () -> greeter.greet(null));
    }

    @Test
    public void greeterThrowsExceptionForBlank() {
        assertThrows(IllegalArgumentException.class, () -> greeter.greet("    "));
    }

    @Test
    public void greeterThrowsExceptionForEmpty() {
        assertThrows(IllegalArgumentException.class, () -> greeter.greet(""));
    }

    @Test
    public void greeterDefaultSaysHello() {
        assertTrue(greeter.greet("Fed").startsWith("Hello"));
    }

    @Test
    public void greeterUsesGreetingGiven() {
        Greeter yoGreeter = new Greeter("Yo");
        assertEquals("Yo, Ada!", yoGreeter.greet("Ada"));
    }

    @Test
    public void greeterGreetsWorldWithOverload() {
        assertEquals("Hello, World!", greeter.greet());
    }
}
