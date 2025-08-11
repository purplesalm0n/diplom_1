package praktikum;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class BurgerTest {

    private Burger burger;
    private Bun bunStub;

    @Before
    public void setUp() {
        burger = new Burger();
        bunStub = new Bun("black bun", 50f); // стаб реального объекта
        burger.setBuns(bunStub);
    }

    @Test
    public void addRemoveMoveIngredientsChangeOrderAndSize() {
        Ingredient i1 = mock(Ingredient.class);
        Ingredient i2 = mock(Ingredient.class);
        Ingredient i3 = mock(Ingredient.class);

        burger.addIngredient(i1);
        burger.addIngredient(i2);
        burger.addIngredient(i3);
        assertEquals(3, burger.ingredients.size());

        // перемещаем последний в начало
        burger.moveIngredient(2, 0);
        assertSame(i3, burger.ingredients.get(0));
        assertSame(i1, burger.ingredients.get(1));
        assertSame(i2, burger.ingredients.get(2));

        // удаляем середину
        burger.removeIngredient(1);
        assertEquals(2, burger.ingredients.size());
        assertSame(i3, burger.ingredients.get(0));
        assertSame(i2, burger.ingredients.get(1));
    }

    @Test
    public void getPriceSumsTwiceBunAndIngredients() {
        Ingredient sauce = mock(Ingredient.class);
        when(sauce.getPrice()).thenReturn(10f);
        Ingredient filling = mock(Ingredient.class);
        when(filling.getPrice()).thenReturn(25.5f);

        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        float expected = 2 * bunStub.getPrice() + 10f + 25.5f;
        assertEquals(expected, burger.getPrice(), 0.0001);

        verify(sauce, atLeastOnce()).getPrice();
        verify(filling, atLeastOnce()).getPrice();
    }

    @Test
    public void getPriceWithNoIngredients() {
        Burger emptyBurger = new Burger();
        Bun bun = new Bun("plain", 10f);
        emptyBurger.setBuns(bun);
        assertEquals(20f, emptyBurger.getPrice(), 0.0001f);
    }

    @Test
    public void receiptContainsHeaderLinesIngredientsAndPrice() {
        Ingredient ing = mock(Ingredient.class);
        when(ing.getType()).thenReturn(IngredientType.SAUCE);
        when(ing.getName()).thenReturn("chili");
        when(ing.getPrice()).thenReturn(10f);

        burger.addIngredient(ing);

        String receipt = burger.getReceipt();

        // Верх и низ чека
        String header = String.format("(==== %s ====)%n", bunStub.getName());
        assertTrue("header top missing", receipt.startsWith(header));
        assertTrue("header bottom missing", receipt.contains("\n" + header));

        // Строка ингредиента — тип в lower case согласно реализации
        assertTrue("ingredient line missing",
                receipt.contains(String.format("= %s %s =%n", "sauce", "chili")));

        // Итоговая цена с форматом %f (6 знаков после запятой)
        float expectedPrice = 2 * bunStub.getPrice() + 10f;
        String priceLine = String.format("%nPrice: %f%n", expectedPrice);
        assertTrue("price line missing", receipt.endsWith(priceLine));
    }
}
