import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TestProduct {

    @Test
    @DisplayName("Valid product price")
    void testValidProduct() {
        Product p = new Product("Item", 10);
        assertEquals(10, p.getPrice());
    }

    @Test
    void testInvalidProduct() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Product("Item", -5);
        });
    }
}