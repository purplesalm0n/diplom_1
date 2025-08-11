package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class BunParameterizedTest {

    @Parameterized.Parameters(name = "{index}: name={0}, price={1}")
    public static Object[][] data() {
        return new Object[][]{
                {"black bun", 100f},
                {"white bun", 50.5f},
                {"", 0f},
        };
    }

    @Parameterized.Parameter(0)
    public String name;

    @Parameterized.Parameter(1)
    public float price;

    @Test
    public void bunStoresName() {
        Bun bun = new Bun(name, price);
        assertEquals(name, bun.getName());
    }

    @Test
    public void bunStoresPrice() {
        Bun bun = new Bun(name, price);
        assertEquals(price, bun.getPrice(), 0.0001);
    }
}
