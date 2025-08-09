import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.*;

import java.util.Arrays;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.*;

@RunWith(Parameterized.class)
public class BurgerTest {

    private Burger burger;

    @Parameterized.Parameters(name = "bun={0}, i1={1}, i2={2} -> total={3}")
    public static Object[][] data() {
        return new Object[][]{
                {100.0f, 30.0f, 20.0f, 250.0f},
                {80.0f,  0.0f,  0.0f, 160.0f},
                {55.5f, 10.0f, 44.5f, 165.5f}
        };
    }

    @Parameterized.Parameter(0)
    public float bunPrice;

    @Parameterized.Parameter(1)
    public float ingredient1Price;

    @Parameterized.Parameter(2)
    public float ingredient2Price;

    @Parameterized.Parameter(3)
    public float expectedTotal;

    @Before
    public void setUp() {
        burger = new Burger();
    }

    @Test
    public void setBunsSetsBun() {
        Bun bun = mock(Bun.class);
        burger.setBuns(bun);
        assertSame("Булочка должна установиться в поле bun", bun, burger.bun);
    }

    @Test
    public void addIngredientAddsToList() {
        Ingredient ingredient = mock(Ingredient.class);
        burger.addIngredient(ingredient);
        assertEquals("После добавления должен быть 1 ингредиент", 1, burger.ingredients.size());
        assertSame("Добавленный ингредиент должен сохраниться", ingredient, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredientRemovesByIndex() {
        Ingredient ingredient1 = mock(Ingredient.class);
        Ingredient ingredient2 = mock(Ingredient.class);
        burger.ingredients.addAll(Arrays.asList(ingredient1, ingredient2));

        burger.removeIngredient(0);

        assertEquals("Должен остаться 1 ингредиент", 1, burger.ingredients.size());
        assertSame("На нулевом индексе должен быть второй ингредиент", ingredient2, burger.ingredients.get(0));
    }

    @Test
    public void moveIngredientChangesOrder() {
        Ingredient ingredient1 = mock(Ingredient.class);
        Ingredient ingredient2 = mock(Ingredient.class);
        Ingredient ingredient3 = mock(Ingredient.class);
        burger.ingredients.addAll(Arrays.asList(ingredient1, ingredient2, ingredient3));

        burger.moveIngredient(0, 2);

        assertSame("На позиции 0 должен быть бывший второй", ingredient2, burger.ingredients.get(0));
        assertSame("На позиции 1 должен быть третий", ingredient3, burger.ingredients.get(1));
        assertSame("На позиции 2 должен оказаться бывший первый", ingredient1, burger.ingredients.get(2));
    }

    @Test
    public void getPriceCalculatesCorrectly_parametrized() {
        Bun bun = mock(Bun.class);
        Ingredient ingredient1 = mock(Ingredient.class);
        Ingredient ingredient2 = mock(Ingredient.class);

        when(bun.getPrice()).thenReturn(bunPrice);
        when(ingredient1.getPrice()).thenReturn(ingredient1Price);
        when(ingredient2.getPrice()).thenReturn(ingredient2Price);

        burger.setBuns(bun);
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        assertEquals(expectedTotal, burger.getPrice(), 0.0001f);

        verify(bun, atLeastOnce()).getPrice();
        verify(ingredient1, atLeastOnce()).getPrice();
        verify(ingredient2, atLeastOnce()).getPrice();
    }

    @Test
    public void getReceiptBuildsExpectedString() {
        Bun bun = mock(Bun.class);
        Ingredient ingredient1 = mock(Ingredient.class);
        Ingredient ingredient2 = mock(Ingredient.class);

        when(bun.getName()).thenReturn("Кунжутная");
        when(bun.getPrice()).thenReturn(100.0f);

        when(ingredient1.getName()).thenReturn("Сыр");
        when(ingredient1.getType()).thenReturn(IngredientType.FILLING);
        when(ingredient1.getPrice()).thenReturn(30.0f);

        when(ingredient2.getName()).thenReturn("Соус фирменный");
        when(ingredient2.getType()).thenReturn(IngredientType.SAUCE);
        when(ingredient2.getPrice()).thenReturn(20.0f);

        burger.setBuns(bun);
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        String expected = new StringBuilder()
                .append(String.format("(==== %s ====)%n", "Кунжутная"))
                .append(String.format("= %s %s =%n", "filling", "Сыр"))
                .append(String.format("= %s %s =%n", "sauce", "Соус фирменный"))
                .append(String.format("(==== %s ====)%n", "Кунжутная"))
                .append(String.format("%nPrice: %f%n", 100.0f * 2 + 30.0f + 20.0f))
                .toString();

        assertEquals("Чек должен соответствовать формату", expected, burger.getReceipt());
    }
}
