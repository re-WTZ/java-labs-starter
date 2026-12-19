package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NoDiscountTest {

    @Test
    public void shouldReturnOriginalPrice() {
        NoDiscount policy = new NoDiscount();

        double result = policy.apply(100);

        assertEquals(100, result);
    }
}