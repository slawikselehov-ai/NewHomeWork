package fruits;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoxTest {

    @Test
    void testWeightAppleBox() {
        Box<Apple> box = new Box<>();
        box.addFruit(new Apple());
        box.addFruit(new Apple());

        assertEquals(2.0f, box.getWeight());
    }

    @Test
    void testWeightOrangeBox() {
        Box<Orange> box = new Box<>();
        box.addFruit(new Orange());

        assertEquals(1.5f, box.getWeight());
    }

    @Test
    void testCompareBoxes() {
        Box<Apple> apples = new Box<>();
        apples.addFruit(new Apple());

        Box<Orange> oranges = new Box<>();
        oranges.addFruit(new Orange());

        assertFalse(apples.compare(oranges));
    }

    @Test
    void testTransfer() {
        Box<Apple> box1 = new Box<>();
        box1.addFruit(new Apple());
        box1.addFruit(new Apple());

        Box<Apple> box2 = new Box<>();

        box1.transferTo(box2);

        assertEquals(0, box1.getCount());
        assertEquals(2, box2.getCount());
    }
}