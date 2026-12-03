package ru.Atlyakov.main;

import java.util.Scanner;

public class InputValidator {

    // Метод для безопасного чтения положительного целого числа
    public static int readPositiveInt(Scanner scanner, String prompt) {
        int value = -1;
        while (value < 0) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                scanner.nextLine();
                if (value < 0) {
                    System.out.println("Ошибка: число должно быть больше 0. Попробуйте снова.");
                }
            } else {
                System.out.println("Ошибка: введено не целое число. Попробуйте снова.");
                scanner.next(); // Очистка некорректного ввода
            }
        }
        return value;
    }

    // Проверка ввода числа
    public static int readInt(Scanner scanner, String prompt) {
        if (prompt != null) {
            System.out.print(prompt);
        }
        while (!scanner.hasNextInt()) {
            System.out.print("Ошибка! Введите целое число: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
        return value;
    }
}