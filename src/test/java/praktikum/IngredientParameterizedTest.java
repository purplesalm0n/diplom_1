package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class IngredientParameterizedTest {

    @Parameterized.Parameters(name = "{index}: type={0}, name={1}, price={2}")
    public static Object[][] data() {
        return new Object[][]{
                {IngredientType.SAUCE, "hot", 10f},
                {IngredientType.FILLING, "cutlet", 200.25f},
                {IngredientType.SAUCE, "", 0f},
        };
    }

    @Parameterized.Parameter(0)
    public IngredientType type;

    @Parameterized.Parameter(1)
    public String name;

    @Parameterized.Parameter(2)
    public float price;

    @Test
    public void ingredientStoresType() {
        Ingredient ing = new Ingredient(type, name, price);
        assertEquals(type, ing.getType());
    }

    @Test
    public void ingredientStoresName() {
        Ingredient ing = new Ingredient(type, name, price);
        assertEquals(name, ing.getName());
    }

    @Test
    public void ingredientStoresPrice() {
        Ingredient ing = new Ingredient(type, name, price);
        assertEquals(price, ing.getPrice(), 0.0001);
    }
}
