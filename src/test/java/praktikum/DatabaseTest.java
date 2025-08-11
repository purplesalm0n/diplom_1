package praktikum;

import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class DatabaseTest {

    @Test
    public void availableBunsContainsExpectedBuns() {
        Database db = new Database();
        List<Bun> buns = db.availableBuns();
        assertEquals(3, buns.size());
        assertEquals("black bun", buns.get(0).getName());
        assertEquals(100f, buns.get(0).getPrice(), 0.0001f);
        assertEquals("white bun", buns.get(1).getName());
        assertEquals(200f, buns.get(1).getPrice(), 0.0001f);
        assertEquals("red bun", buns.get(2).getName());
        assertEquals(300f, buns.get(2).getPrice(), 0.0001f);
    }

    @Test
    public void availableIngredientsContainsExpectedIngredients() {
        Database db = new Database();
        List<Ingredient> ingredients = db.availableIngredients();
        assertEquals(6, ingredients.size());

        assertEquals(IngredientType.SAUCE, ingredients.get(0).getType());
        assertEquals("hot sauce", ingredients.get(0).getName());
        assertEquals(100f, ingredients.get(0).getPrice(), 0.0001f);

        assertEquals(IngredientType.SAUCE, ingredients.get(1).getType());
        assertEquals("sour cream", ingredients.get(1).getName());
        assertEquals(200f, ingredients.get(1).getPrice(), 0.0001f);

        assertEquals(IngredientType.SAUCE, ingredients.get(2).getType());
        assertEquals("chili sauce", ingredients.get(2).getName());
        assertEquals(300f, ingredients.get(2).getPrice(), 0.0001f);

        assertEquals(IngredientType.FILLING, ingredients.get(3).getType());
        assertEquals("cutlet", ingredients.get(3).getName());
        assertEquals(100f, ingredients.get(3).getPrice(), 0.0001f);

        assertEquals(IngredientType.FILLING, ingredients.get(4).getType());
        assertEquals("dinosaur", ingredients.get(4).getName());
        assertEquals(200f, ingredients.get(4).getPrice(), 0.0001f);

        assertEquals(IngredientType.FILLING, ingredients.get(5).getType());
        assertEquals("sausage", ingredients.get(5).getName());
        assertEquals(300f, ingredients.get(5).getPrice(), 0.0001f);
    }
}
