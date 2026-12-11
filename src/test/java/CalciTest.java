import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalciTest {
    Calci calci = new Calci();

    @Test
    public void testAdd() {
        assertEquals(15, calci.add(10, 5));
    }
    @Test
    public void testSubtract() {
        assertEquals(5, calci.subtract(10, 5));
    }
    @Test
    public void testMultiply() {
        assertEquals(50, calci.multiply(10, 5));
    }
    @Test
    public void testDivide() {
        assertEquals(2, calci.divide(10, 5));
    }
}
