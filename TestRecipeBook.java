import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

@Execution(ExecutionMode.CONCURRENT)
public class TestRecipeBook {

    @Test
    void testAddRecipe() {
        RecipeBook rb = new RecipeBook();
        assertTrue(rb.addRecipe("Tea"));
    }

    @Test
    void testInvalidRecipe() {
        RecipeBook rb = new RecipeBook();
        assertThrows(Exception.class, () -> rb.addRecipe(null));
    }
}