package ru.Atlyakov.fractions;

public final class FractionThree {
    private final int numerator;   // Числитель (неизменяемый)
    private final int denominator; // Знаменатель (неизменяемый)

    // Конструктор с нормализацией знака
    public FractionThree(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю.");
        }

        // Знаменатель не может быть отрицательным: переносим знак в числитель
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        this.numerator = numerator;
        this.denominator = denominator;
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    // --- Сложение ---
    public FractionThree sum(FractionThree other) {
        int newNum = this.numerator * other.denominator + other.numerator * this.denominator;
        int newDen = this.denominator * other.denominator;
        return new FractionThree(newNum, newDen);
    }

    public FractionThree sum(int n) {
        return new FractionThree(this.numerator + n * this.denominator, this.denominator);
    }

    // --- Вычитание ---
    public FractionThree minus(FractionThree other) {
        int newNum = this.numerator * other.denominator - other.numerator * this.denominator;
        int newDen = this.denominator * other.denominator;
        return new FractionThree(newNum, newDen);
    }

    public FractionThree minus(int n) {
        return new FractionThree(this.numerator - n * this.denominator, this.denominator);
    }

    // --- Умножение ---
    public FractionThree mul(FractionThree other) {
        return new FractionThree(this.numerator * other.numerator, this.denominator * other.denominator);
    }

    public FractionThree mul(int n) {
        return new FractionThree(this.numerator * n, this.denominator);
    }

    // --- Деление ---
    public FractionThree div(FractionThree other) {
        if (other.numerator == 0) {
            throw new ArithmeticException("Деление на ноль невозможно.");
        }
        return new FractionThree(this.numerator * other.denominator, this.denominator * other.numerator);
    }

    public FractionThree div(int n) {
        return new FractionThree(this.numerator, this.denominator * n);
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}