package ru.Atlyakov.fractions;

public class FractionOne {
    private final int numerator;   // Числитель (неизменяемый)
    private final int denominator; // Знаменатель (неизменяемый)

    // Конструктор с нормализацией знака
    public FractionOne(int numerator, int denominator) {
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
    public FractionOne sum(FractionOne other) {
        int newNum = this.numerator * other.denominator + other.numerator * this.denominator;
        int newDen = this.denominator * other.denominator;
        return new FractionOne(newNum, newDen);
    }

    public FractionOne sum(int n) {
        return new FractionOne(this.numerator + n * this.denominator, this.denominator);
    }

    // --- Вычитание ---
    public FractionOne minus(FractionOne other) {
        int newNum = this.numerator * other.denominator - other.numerator * this.denominator;
        int newDen = this.denominator * other.denominator;
        return new FractionOne(newNum, newDen);
    }

    public FractionOne minus(int n) {
        return new FractionOne(this.numerator - n * this.denominator, this.denominator);
    }

    // --- Умножение ---
    public FractionOne mul(FractionOne other) {
        return new FractionOne(this.numerator * other.numerator, this.denominator * other.denominator);
    }

    public FractionOne mul(int n) {
        return new FractionOne(this.numerator * n, this.denominator);
    }

    // --- Деление ---
    public FractionOne div(FractionOne other) {
        if (other.numerator == 0) {
            throw new ArithmeticException("Деление на ноль невозможно.");
        }
        return new FractionOne(this.numerator * other.denominator, this.denominator * other.numerator);
    }

    public FractionOne div(int n) {
        if (n == 0) {
            throw new ArithmeticException("Деление на ноль невозможно.");
        }
        return new FractionOne(this.numerator, this.denominator * n);
    }

    @Override
    public String toString() {
        return "" + numerator + "/" + denominator;
    }
}