package ru.Atlyakov.main;

import ru.Atlyakov.cityes.BidirectionalCity;
import ru.Atlyakov.cityes.CityOne;
import ru.Atlyakov.fractions.FractionFour;
import ru.Atlyakov.fractions.FractionOne;
import ru.Atlyakov.fractions.FractionThree;
import ru.Atlyakov.point.PointClone;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {

    // Задание 1.4 Дроби
    private static void runFractionOneTask(Scanner scanner) {
        System.out.println("\n--- Задание 1.4: Неизменяемые дроби (ru.Atlyakov.fractions.FractionOne) ---");

        FractionOne f1 = readFractionOne(scanner, "f1");
        FractionOne f2 = readFractionOne(scanner, "f2");

        System.out.println("\nСозданы дроби: f1 = " + f1 + ", f2 = " + f2);

        System.out.println("\nПроверка неизменяемости после операций:");
        System.out.println(f1 + " + " + f2 + " = " + f1.sum(f2));
        System.out.println(f1 + " - " + f2 + " = " + f1.minus(f2));
        System.out.println(f1 + " * " + f2 + " = " + f1.mul(f2));

        try {
            System.out.println(f1 + " : " + f2 + " = " + f1.div(f2));
        } catch (ArithmeticException e) {
            System.out.println("f1.div(f2) -> ошибка: " + e.getMessage());
        }

        System.out.println("После всех операций f1 по-прежнему равна " + f1 + ", а f2 = " + f2);
    }

    private static FractionOne readFractionOne(Scanner scanner, String name) {
        while (true) {
            System.out.println("\nВвод дроби (" + name + "):");
            int numerator = InputValidator.readInt(scanner, "  - Введите числитель: ");
            int denominator = InputValidator.readInt(scanner, "  - Введите знаменатель (не 0): ");

            try {
                return new FractionOne(numerator, denominator);
            } catch (IllegalArgumentException e) {
                System.out.println("  [!] " + e.getMessage() + " Повторите ввод.");
            }
        }
    }

    // Задание 1.10 Дороги
    private static void runCityOneTask(Scanner scanner) {
        System.out.println("\n=== Задание: Дороги (ru.Atlyakov.cityes.CityOne) ===");
        int count = InputValidator.readInt(scanner, "Введите количество городов (не меньше двух): ");

        while (count < 2) {
            System.out.println("[!] Количество городов должно быть не меньше двух.");
            count = InputValidator.readInt(scanner, "Введите количество городов (не меньше двух): ");
        }

        List<CityOne> cities = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            String name;
            while (true) {
                System.out.print("Введите название города №" + (i + 1) + ": ");
                name = scanner.nextLine().trim();
                if (!name.isEmpty()) {
                    break;
                }
                System.out.println("[!] Название города не может быть пустым.");
            }
            cities.add(new CityOne(name));
        }

        while (true) {
            System.out.println("\nСписок городов:");
            for (int i = 0; i < cities.size(); i++) {
                System.out.println("  " + i + " — " + cities.get(i));
            }

            System.out.println("\nДействия:");
            System.out.println("  1. Добавить дорогу");
            System.out.println("  2. Удалить дорогу");
            System.out.println("  3. Создать новый город сразу с дорогами");
            System.out.println("  0. Завершить задание и вернуться в меню");

            int action = InputValidator.readInt(scanner, "Выберите действие: ");

            if (action == 0) {
                break;
            } else if (action == 1) {
                System.out.println("\n--- Добавление дороги ---");
                int fromIdx = readCityIndex(scanner, cities, "Введите номер города, откуда будет идти дорога: ");
                int toIdx = readCityIndex(scanner, cities, "Введите номер города, в который идёт дорога: ");

                if (fromIdx == toIdx) {
                    System.out.println("[!] Дорога из города в самого себя не добавляется.");
                    continue;
                }

                int cost = InputValidator.readInt(scanner, "Введите стоимость дороги: ");
                cities.get(fromIdx).addPath(cities.get(toIdx), cost);
                System.out.println("Дорога из города \"" + cities.get(fromIdx).getName()
                        + "\" в город \"" + cities.get(toIdx).getName()
                        + "\" со стоимостью " + cost + " добавлена.");
            } else if (action == 2) {
                System.out.println("\n--- Удаление дороги ---");
                int fromIdx = readCityIndex(scanner, cities, "Введите номер первого города: ");
                int toIdx = readCityIndex(scanner, cities, "Введите номер второго города: ");
                cities.get(fromIdx).removePath(cities.get(toIdx));
                System.out.println("Операция удаления дороги выполнена.");
            } else if (action == 3) {
                System.out.println("\n--- Создание города с дорогами ---");
                CityOne createdCity = createCityWithPathsFromInput(scanner, cities);
                cities.add(createdCity);
                System.out.println("Город создан и добавлен в список: " + createdCity);
            } else {
                System.out.println("[!] Неизвестная команда.");
            }
        }

        System.out.println("\nИтоговое состояние городов:");
        for (CityOne city : cities) {
            System.out.println("  " + city);
        }
    }

    private static CityOne createCityWithPathsFromInput(Scanner scanner, List<CityOne> cities) {
        String name;
        while (true) {
            System.out.print("Введите название нового города: ");
            name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                break;
            }
            System.out.println("[!] Название города не может быть пустым.");
        }

        List<CityOne.Path> initialPaths = new ArrayList<>();

        if (cities.isEmpty()) {
            System.out.println("Пока нет других городов для связей — город будет создан без путей.");
            return new CityOne(name, initialPaths);
        }

        int pathCount = InputValidator.readInt(scanner, "Сколько дорог добавить при создании? ");
        while (pathCount < 0) {
            System.out.println("[!] Количество дорог не может быть отрицательным.");
            pathCount = InputValidator.readInt(scanner, "Сколько дорог добавить при создании? ");
        }

        for (int i = 0; i < pathCount; i++) {
            System.out.println("\nВыберите город назначения для дороги №" + (i + 1) + ":");
            for (int j = 0; j < cities.size(); j++) {
                System.out.println("  " + j + " — " + cities.get(j).getName());
            }

            int targetIdx = readCityIndex(scanner, cities, "Введите номер города: ");
            CityOne target = cities.get(targetIdx);

            boolean alreadyAdded = false;
            for (CityOne.Path p : initialPaths) {
                if (p.getTarget() == target) {
                    alreadyAdded = true;
                    break;
                }
            }

            if (alreadyAdded) {
                System.out.println("[!] Путь в город \"" + target.getName() + "\" уже указан, пропускаем.");
                continue;
            }

            int cost = InputValidator.readInt(scanner, "Введите стоимость дороги: ");
            initialPaths.add(new CityOne.Path(target, cost));
        }

        return new CityOne(name, initialPaths);
    }

    private static int readCityIndex(Scanner scanner, List<CityOne> cities, String prompt) {
        while (true) {
            int idx = InputValidator.readInt(scanner, prompt);
            if (idx >= 0 && idx < cities.size()) {
                return idx;
            }
            System.out.println("[!] Номер города должен быть от 0 до " + (cities.size() - 1) + ".");
        }
    }



    // Задание 3.1
    private static void runFractionThreeInheritanceCheck() {
        System.out.println("\n=== Проверка запрета наследования: ru.Atlyakov.fractions.FractionThree ===");

        boolean isFinal = java.lang.reflect.Modifier.isFinal(FractionThree.class.getModifiers());
        System.out.println("Класс объявлен как final (наследование невозможно): " + isFinal);
        System.out.println("Попытка написать 'extends ru.Atlyakov.fractions.FractionThree' вызовет ошибку компиляции.");
    }

    // Задание 4.2 Дробь это число
    private static void runFractionFourTask(Scanner scanner) {
        System.out.println("\n=== Задание: Дробь это число (ru.Atlyakov.fractions.FractionFour extends Number) ===");

        FractionFour first = readFractionFour(scanner, "первой дроби");
        FractionFour second = readFractionFour(scanner, "второй дроби");

        // Демонстрация полиморфизма: ru.Atlyakov.fractions.FractionFour как Number
        List<Number> numbers = new ArrayList<>();
        numbers.add(first);
        numbers.add(second);

        System.out.println("\nПредставление как Number (приведение к примитивам):");
        for (Number num : numbers) {
            System.out.println("  Объект [" + num + "]:");
            System.out.println("    intValue()    = " + num.intValue());
            System.out.println("    longValue()   = " + num.longValue());
            System.out.println("    floatValue()  = " + num.floatValue());
            System.out.println("    doubleValue() = " + num.doubleValue());
        }

        System.out.println("\nСумма значений через Number.doubleValue(): " + sumAsDouble(numbers));
    }

    private static FractionFour readFractionFour(Scanner scanner, String name) {
        while (true) {
            System.out.println("\nВвод дроби (" + name + "):");
            int numerator = InputValidator.readInt(scanner, "  - Введите числитель: ");
            int denominator = InputValidator.readInt(scanner, "  - Введите знаменатель (не 0): ");

            try {
                return new FractionFour(numerator, denominator);
            } catch (IllegalArgumentException e) {
                System.out.println("  [!] " + e.getMessage() + " Повторите ввод.");
            }
        }
    }

    private static double sumAsDouble(List<Number> numbers) {
        double total = 0.0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }

    // Задание 5.1 Сложение
    private static void runAdditionTask(Scanner scanner) {
        System.out.println("\n=== Задание 5.1: Сложение числовых значений ===");
        System.out.println("1 - Выполнить готовые примеры из задания");
        System.out.println("2 - Ввести набор чисел вручную");
        int mode = InputValidator.readInt(scanner, "Выберите режим (1 или 2): ");

        if (mode == 1) {
            double res1 = NumberUtils.sum(2, new FractionFour(3, 5), 2.3);
            System.out.println("2 + 3/5 + 2.3 = " + res1);

            double res2 = NumberUtils.sum(3.6, new FractionFour(49, 12), 3, new FractionFour(3, 2));
            System.out.println("3.6 + 49/12 + 3 + 3/2 = " + res2);

            double res3 = NumberUtils.sum(new FractionFour(1, 3), 1);
            System.out.println("1/3 + 1 = " + res3);
            return;
        }

        int count = InputValidator.readInt(scanner, "Сколько чисел нужно сложить? ");
        if (count <= 0) {
            System.out.println("Количество чисел должно быть больше нуля.");
            return;
        }

        List<Number> values = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            System.out.println("\nЭлемент " + i + " из " + count + ":");
            System.out.println("  1 - Целое число (int)");
            System.out.println("  2 - Вещественное число (double)");
            System.out.println("  3 - Дробь (ru.Atlyakov.fractions.FractionFour)");

            int typeChoice = InputValidator.readInt(scanner, "  Выберите тип: ");
            switch (typeChoice) {
                case 1 -> values.add(InputValidator.readInt(scanner, "  Введите целое число: "));
                case 2 -> values.add(readDouble(scanner, "  Введите вещественное число (например, 2.3): "));
                case 3 -> values.add(readFractionFour(scanner, "элемент " + i));
                default -> {
                    System.out.println("  [!] Неверный тип, повторно введите элемент " + i + ".");
                    i--;
                }
            }
        }

        double result = NumberUtils.sum(values.toArray(new Number[0]));
        System.out.println("\nИтоговая сумма (double): " + result);
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException ex) {
                System.out.println("  [!] Введите корректное вещественное число.");
            }
        }
    }

    // Задание 6.5 Сравнение городов
    private static void runCityComparisonTask(Scanner scanner) {
        System.out.println("\n=== Задание 6: Сравнение городов (equals) ===");

        int count = InputValidator.readInt(scanner, "Введите количество городов для проверки (не меньше двух): ");
        while (count < 2) {
            System.out.println("[!] Количество городов должно быть не меньше двух.");
            count = InputValidator.readInt(scanner, "Введите количество городов для проверки (не меньше двух): ");
        }

        List<CityOne> cities = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            String name;
            while (true) {
                System.out.print("Введите название города №" + (i + 1) + ": ");
                name = scanner.nextLine().trim();
                if (!name.isEmpty()) {
                    break;
                }
                System.out.println("[!] Название города не может быть пустым.");
            }

            System.out.println("Выберите тип города:");
            System.out.println("  1. Обычный город (ru.Atlyakov.cityes.CityOne)");
            System.out.println("  2. Двусторонний город (ru.Atlyakov.cityes.BidirectionalCity)");
            int type = InputValidator.readInt(scanner, "Ваш выбор: ");

            if (type == 2) {
                cities.add(new BidirectionalCity(name));
            } else {
                if (type != 1) {
                    System.out.println("[!] Неизвестный тип, создан обычный город (ru.Atlyakov.cityes.CityOne).");
                }
                cities.add(new CityOne(name));
            }
        }

        while (true) {
            System.out.println("\nТекущие города:");
            for (int i = 0; i < cities.size(); i++) {
                CityOne c = cities.get(i);
                String kind = (c instanceof BidirectionalCity) ? "ru.Atlyakov.cityes.BidirectionalCity" : "ru.Atlyakov.cityes.CityOne";
                System.out.println("  " + i + " — " + c + " [" + kind + "]");
            }

            System.out.println("\nДействия:");
            System.out.println("  1. Добавить дорогу");
            System.out.println("  2. Удалить дорогу");
            System.out.println("  3. Сравнить два города (equals)");
            System.out.println("  0. Вернуться в меню");

            int action = InputValidator.readInt(scanner, "Выберите действие: ");

            if (action == 0) {
                break;
            } else if (action == 1) {
                int fromIdx = readCityIndex(scanner, cities, "Введите номер города, откуда идёт дорога: ");
                int toIdx = readCityIndex(scanner, cities, "Введите номер города, куда идёт дорога: ");

                if (fromIdx == toIdx) {
                    System.out.println("[!] Дорога из города в самого себя не добавляется.");
                    continue;
                }

                int cost = InputValidator.readInt(scanner, "Введите стоимость дороги: ");
                cities.get(fromIdx).addPath(cities.get(toIdx), cost);
                System.out.println("Дорога добавлена.");
            } else if (action == 2) {
                int fromIdx = readCityIndex(scanner, cities, "Введите номер первого города: ");
                int toIdx = readCityIndex(scanner, cities, "Введите номер второго города: ");
                cities.get(fromIdx).removePath(cities.get(toIdx));
                System.out.println("Операция удаления выполнена.");
            } else if (action == 3) {
                int firstIdx = readCityIndex(scanner, cities, "Введите номер первого города: ");
                int secondIdx = readCityIndex(scanner, cities, "Введите номер второго города: ");

                CityOne first = cities.get(firstIdx);
                CityOne second = cities.get(secondIdx);

                System.out.println("\nРезультат сравнения:");
                System.out.println("  Город 1: " + first);
                System.out.println("  Город 2: " + second);
                System.out.println("  Город 1 = Город 2: " + first.equals(second));
                System.out.println("  Город 2 = Город 1:: " + second.equals(first));
            } else {
                System.out.println("[!] Неизвестная команда.");
            }
        }
    }

    // Задание 8.4 Клон точки
    private static void runPointClone(Scanner scanner){
        double x = readDouble(scanner, "Введите координату X: ");
        double y = readDouble(scanner, "Введите координату Y: ");

        PointClone original = new PointClone(x, y);
        PointClone copy = original.clone();

        System.out.println("Оригинал: " + original);
        System.out.println("Копия: " + copy);
        System.out.println("Это один и тот же объект в памяти? " + (original == copy));
        System.out.println("Равны по состоянию? " + original.equals(copy));
    }

    public static void main(String[] args) {
        if (args.length >= 2) {
            double powResult = NumberUtils.power(args[0], args[1]);
            System.out.println("Результат возведения в степень: " + powResult);
        }
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n========================================");
            System.out.println("   ЛАБОРАТОРНАЯ РАБОТА №3 — МЕНЮ ЗАДАНИЙ");
            System.out.println("========================================");
            System.out.println("1. Задание 1.4 (Дроби)");
            System.out.println("2. Задание 1.10 (Дороги)");
            System.out.println("3. Задание 3.1 (Запретная дробь)");
            System.out.println("4. Задание 4.2 (Дробь это число)");
            System.out.println("5. Задание 5.1 (Сложение)");
            System.out.println("6. Задание 6.5 (Сравнение городов)");
            System.out.println("7. Задание 8.4 (Клон точки)");
            System.out.println("0. Выход из программы");
            System.out.println("----------------------------------------");

            choice = InputValidator.readPositiveInt(scanner, "Выберите номер пункта (0-6): ");

            switch (choice) {
                case 1:
                    runFractionOneTask(scanner);
                    break;
                case 2:
                    runCityOneTask(scanner);
                    break;
                case 3:
                    runFractionThreeInheritanceCheck();
                    break;
                case 4:
                    runFractionFourTask(scanner);
                    break;
                case 5:
                    runAdditionTask(scanner);
                    break;
                case 6:
                    runCityComparisonTask(scanner);
                    break;
                case 7:
                    runPointClone(scanner);
                    break;
                case 0:
                    System.out.println("Выход из программы. До свидания!");
                    break;
            }

        } while (choice != 0);

        scanner.close();
    }
}