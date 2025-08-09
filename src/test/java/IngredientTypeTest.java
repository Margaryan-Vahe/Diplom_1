import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.IngredientType;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class IngredientTypeTest {

    @Parameterized.Parameters(name = "{index}: expected={0}")
    public static Object[][] data() {
        return new Object[][]{
                {"SAUCE", IngredientType.SAUCE},
                {"FILLING", IngredientType.FILLING}
        };
    }

    @Parameterized.Parameter(0)
    public String expectedName;

    @Parameterized.Parameter(1)
    public IngredientType type;

    @Test
    public void ingredientTypeHasCorrectName() {
        assertEquals("Название константы enum должно совпадать", expectedName, type.name());
    }
}
