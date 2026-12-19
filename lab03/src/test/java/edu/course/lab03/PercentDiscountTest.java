package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class PercentDiscountTest {

    @Test
    public void shouldApplyPercentDiscount() {
        PercentDiscount policy = new PercentDiscount(20);

        double result = policy.apply(100);

        assertEquals(80, result);
    }

    @Test
    public void shouldRejectNegativePrice() {
        PercentDiscount policy = new PercentDiscount(20);

        assertThrows(IllegalArgumentException.class,
                () -> policy.apply(-100));
    }
}