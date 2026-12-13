package guru.springframework;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GreetingTest {

    private Greeting greeting;

    @BeforeAll
    static void beforeAll() {
        System.out.println("Before all tests...");
    }

    @BeforeEach
    void setUp() {
        System.out.println("Before each test...");
         greeting = new Greeting();
    }

    @Test
    void testHelloWorld() {
        assertEquals("Hello World", greeting.helloWorld());
    }

    @Test
    void testHelloWorld2() {
        assertEquals("Hello Chris", greeting.helloWorld("Chris"));
    }
}
