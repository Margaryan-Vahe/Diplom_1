import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.Bun;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class BunTest {

    private final String expectedName;
    private final float expectedPrice;

    public BunTest(String expectedName, float expectedPrice) {
        this.expectedName = expectedName;
        this.expectedPrice = expectedPrice;
    }

    @Parameterized.Parameters(name = "Тест с name = {0}, price = {1}")
    public static Object[][] getData() {
        return new Object[][]{
                {"Белый", 100.0f},
                {"Чёрный", 50.5f},
                {"С кунжутом", 75.75f}
        };
    }

    @Test
    public void getNameReturnsCorrectName() {
        Bun bun = new Bun(expectedName, expectedPrice);
        assertEquals("Название булочки не совпадает", expectedName, bun.getName());
    }

    @Test
    public void getPriceReturnsCorrectPrice() {
        Bun bun = new Bun(expectedName, expectedPrice);
        assertEquals("Цена булочки не совпадает", expectedPrice, bun.getPrice(), 0.0f);
    }
}
