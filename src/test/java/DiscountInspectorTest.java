import org.example.DiscountInspector;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class DiscountInspectorTest {

    private final DiscountInspector inspector = new DiscountInspector();

    @Test
    public void testGuestDiscount() {
        assertEquals(0, inspector.calculateDiscount(200, "GUEST"));
    }

    @Test
    public void testMemberDiscountLowPrice() {
        // Test mức giá < 100
        assertEquals(0.05, inspector.calculateDiscount(50, "MEMBER"), 0.001);
    }

    @Test
    public void testVIPDiscountHighPrice() {
        assertEquals(0.20, inspector.calculateDiscount(150, "VIP"), 0.001);
    }

    @Test
    public void testNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            inspector.calculateDiscount(-10, "VIP");
        });
    }

    @Test
    public void testInvalidMember() {
        assertThrows(IllegalArgumentException.class, () -> {
            inspector.calculateDiscount(100, "ALIEN");
        });
    }
}