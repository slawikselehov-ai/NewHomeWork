import org.testng.Assert;
import org.testng.annotations.Test;

public class FactorialTest {

    @Test
    public void testZero() {
        Assert.assertEquals(Factorial.calculate(0), 1);
    }

    @Test
    public void testFive() {
        Assert.assertEquals(Factorial.calculate(5), 120);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegative() {
        Factorial.calculate(-1);
    }
}