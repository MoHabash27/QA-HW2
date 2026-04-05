import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TestUserService {

    @Test
    void testValidUser() {
        UserService us = new UserService();
        assertTrue(us.register("user"));
    }

    @Test
    void testInvalidUser() {
        UserService us = new UserService();
        assertThrows(Exception.class, () -> us.register(null));
    }
}