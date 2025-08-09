package praktikum;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class BunTest {

    @Test
    public void testGetName() {
        Bun bun = new Bun("Булочка", 100.0f);
        assertEquals("Булочка", bun.getName());
    }

    @Test
    public void testGetPrice() {
        Bun bun = new Bun("Булочка", 100.0f);
        assertEquals(100.0f, bun.getPrice(), 0.0f);
    }
}