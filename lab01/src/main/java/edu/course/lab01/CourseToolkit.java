package edu.course.lab01;

/**
 * Небольшие методы для первой лабораторной работы.
 */
public final class CourseToolkit {

    private CourseToolkit() {
        // Утилитарный класс не должен иметь экземпляров.
    }

    /**
     * Возвращает true, если число четное.
     */
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    /**
     * Возвращает true, если число Prime.
     */
    public static boolean isPrime(int number) {
        if (number <=1) {
            return false;
        }
        for (int i = 2 ; i * i <=number; i+=1) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Возвращает true, если строка является палиндромом.
     */
    public static boolean  isPalindrome (String text) {
        if (text == null || text.equals("")) {
           throw new IllegalArgumentException("Text cannot be null or empty");
        }
        String reversed = new StringBuilder().append(text).reverse().toString();
        return text.equals(reversed);
         
    }

    public static double average(int[] values) {
    if (values == null || values.length == 0) {
        throw new IllegalArgumentException("Text cannot be null or empty");
    }

    int sum = 0;
    for (int value : values) {
        sum += value;
    }
    return (double) sum / values.length;
}

    public static int min(int[] values) {
    if (values == null || values.length == 0) {
        throw new IllegalArgumentException("Array cannot be null or empty");
    }

    int min = values[0];

    for (int value : values) {
        if (value < min) {
            min = value;
        }
    }

    return min;
}

    public static int max(int[] values) {
    if (values == null || values.length == 0) {
        throw new IllegalArgumentException("Array cannot be null or empty");
    }

    int max = values[0];

    for (int value : values) {
        if (value > max) {
            max = value;
        }
    }

    return max;
}

}
