import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.time.Duration;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestCalculator {

    static Calculator calc;

    @BeforeAll
    static void setupAll() {
        System.out.println("Setup complete");
        calc = new Calculator();
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("All tests done");
    }

    @BeforeEach
    void beforeEach() {
        System.out.println("Starting test...");
    }

    @AfterEach
    void afterEach() {
        System.out.println("Test finished");
    }

    @Test
    @Order(1)
    @DisplayName("Addition Test")
    void testAdd() {
        assertEquals(5, calc.add(2,3));
    }

    @Test
    @Order(2)
    @DisplayName("Division by zero")
    void testDivideInvalid() {
        assertThrows(ArithmeticException.class, () -> calc.divide(5,0));
    }

    @ParameterizedTest
    @ValueSource(ints = {1,2,3})
    void testMultiply(int num) {
        assertTrue(calc.multiply(num,2) > 0);
    }

    @Test
    void timeoutTest() {
        assertTimeout(Duration.ofSeconds(1), () -> {
            calc.add(1,2);
        });
    }

    @Test
    @Disabled("Fix logic to pass")
    void failingTest() {
        assertEquals(10, calc.add(2,2));
    }
}