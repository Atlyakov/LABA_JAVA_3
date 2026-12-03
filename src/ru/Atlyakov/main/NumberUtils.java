package ru.Atlyakov.main;

import java.util.List;
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public final class NumberUtils {

    private NumberUtils() {
        // Запрещаем создание экземпляров утилитного класса
    }

    public static double sum(Number... numbers) {
        if (numbers == null) {
            return 0.0;
        }
        double total = 0.0;
        for (Number number : numbers) {
            if (number != null) {
                total += number.doubleValue();
            }
        }
        return total;
    }

    // Задание 7.3
    public static double power(String xStr, String yStr) {
        int x = parseInt(xStr);
        int y = parseInt(yStr);
        return pow(x, y);
    }
}