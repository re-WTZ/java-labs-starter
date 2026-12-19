package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class PriceCalculatorTest {

    @Test
    void shouldCalculatePriceWithDiscount() {
        PriceCalculator calculator =
                new PriceCalculator(new PercentDiscount(20));

        double result = calculator.calculate(100);

        assertEquals(80.0, result, 0.0001);
    }

    @Test
    void shouldReplaceDiscountPolicy() {
        PriceCalculator calculator =
                new PriceCalculator(new NoDiscount());

        calculator.setDiscountPolicy(new PercentDiscount(20));

        double result = calculator.calculate(100);

        assertEquals(80.0, result, 0.0001);
    }
}