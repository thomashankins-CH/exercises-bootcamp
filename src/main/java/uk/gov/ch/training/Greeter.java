package uk.gov.ch.training;

public class Greeter {

    private String greeting;

    public Greeter() {
        greeting = "Hello";
    }

    public Greeter(String greeting) {
        this.greeting = greeting;
    }

    public String greet(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name should not be null or blank");
        }

        return greeting + ", " + name + "!";
    }

    public String greet() {

        return this.greet("World");
    }
}
