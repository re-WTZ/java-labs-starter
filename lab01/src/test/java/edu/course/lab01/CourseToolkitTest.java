package edu.course.lab01;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class CourseToolkitTest {

    @Test
    void returnsTrueForEvenNumber() {
        boolean result = CourseToolkit.isEven(8);

        assertTrue(result);
    }

    @Test
    void returnsFalseForOddNumber() {
        boolean result = CourseToolkit.isEven(7);

        assertFalse(result);
    }

    @Test
    void returnsTrueForZero() {
        boolean result = CourseToolkit.isEven(0);

        assertTrue(result);
    }

    @Test
    void returnsTrueForNegativeEvenNumber() {
        boolean result = CourseToolkit.isEven(-8);

        assertTrue(result);
    }

    @Test 
    void returnsTrueForPrimeNumber() {
        boolean result = CourseToolkit.isPrime(7);
        assertTrue(result);
    }

    @Test
    void returnsFalseForNotPrimeNumber() {
        boolean result = CourseToolkit.isPrime(8);
        assertFalse(result);
    }

    @Test 
    void returnsFalseForNegativeNumber() {
        boolean result = CourseToolkit.isPrime(-7);
        assertFalse(result);
    }

    @Test 
    void returnsFalseForZero() {
        boolean result = CourseToolkit.isPrime(0);
        assertFalse(result);
    }

    @Test 
    void returnsFalseForOne() {
        boolean result = CourseToolkit.isPrime(1);
        assertFalse(result);
    }

    @Test 
    void returnsTrueForTwo() {
        boolean result = CourseToolkit.isPrime(2);
        assertTrue(result);
    }

    @Test 
    void returnTrueForPalindrome() {
        boolean result = CourseToolkit.isPalindrome("level");
        assertTrue(result);
    }
    
    @Test
    void returnFalseForCasePalindrome() { 
        boolean result = CourseToolkit.isPalindrome("Level");
        assertFalse(result);
    }    

    @Test
    void returnFalseForNotPalindrome() {
        boolean result = CourseToolkit.isPalindrome("qwerty");
        assertFalse(result);
    }
    
    @Test
    void returnsAverageForPositiveNumbers() {
    int[] values = {10, 20, 30, 40};

    double result = CourseToolkit.average(values);

    assertEquals(25.0, result);
}

    @Test
    void returnsAverageForNegativeNumbers() {
        int[] values = {-10, -20, -30, -40};

        double result = CourseToolkit.average(values);

        assertEquals(-25.0, result);
    }

    @Test
    void returnsAverageForMixedNumbers() {
        int[] values = {-10, 20, -30, 40};

        double result = CourseToolkit.average(values);

        assertEquals(5.0, result);
    }

    @Test
    void returnsAverageForSingleElement() {
        int[] values = {42};

        double result = CourseToolkit.average(values);

        assertEquals(42.0, result);
    }

    @Test
void returnsMinimumValue() {
    int[] values = {10, -5, 30, 2, 15};

    assertEquals(-5, CourseToolkit.min(values));
}

@Test
void returnsMaximumValue() {
    int[] values = {10, -5, 30, 2, 15};

    assertEquals(30, CourseToolkit.max(values));
}
    
}
