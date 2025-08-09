import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class IngredientTest {

    @Parameterized.Parameters(name = "{index}: type={0}, name={1}, price={2}")
    public static Object[][] data() {
        return new Object[][]{
                {IngredientType.SAUCE,   "Соус фирменный", 19.9f},
                {IngredientType.FILLING, "Сыр",             30.0f},
                {IngredientType.SAUCE,   "BBQ",              0.0f},
                {IngredientType.FILLING, "Бекон",           40.5f}
        };
    }

    @Parameterized.Parameter(0)
    public IngredientType type;

    @Parameterized.Parameter(1)
    public String name;

    @Parameterized.Parameter(2)
    public float price;

    private Ingredient ingredient;

    @Before
    public void setUp() {
        ingredient = new Ingredient(type, name, price);
    }

    @Test
    public void getTypeReturnsCorrectType() {
        assertEquals("Тип ингредиента должен совпадать", type, ingredient.getType());
    }

    @Test
    public void getNameReturnsCorrectName() {
        assertEquals("Имя ингредиента должно совпадать", name, ingredient.getName());
    }

    @Test
    public void getPriceReturnsCorrectPrice() {
        assertEquals("Цена ингредиента должна совпадать", price, ingredient.getPrice(), 0.0f);
    }
}
