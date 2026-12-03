package ru.Atlyakov.fractions;

public final class FractionFour extends Number {
    private final int numerator;   // Числитель (неизменяемый)
    private final int denominator; // Знаменатель (неизменяемый)

    public FractionFour(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю.");
        }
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

    @Override
    public int intValue() {
        return numerator / denominator;
    }

    @Override
    public long longValue() {
        return (long) numerator / denominator;
    }

    @Override
    public float floatValue() {
        return (float) numerator / denominator;
    }

    @Override
    public double doubleValue() {
        return (double) numerator / denominator;
    }

    // --- Сложение ---
    public FractionFour sum(FractionFour other) {
        int newNum = this.numerator * other.denominator + other.numerator * this.denominator;
        int newDen = this.denominator * other.denominator;
        return new FractionFour(newNum, newDen);
    }

    public FractionFour sum(int n) {
        return new FractionFour(this.numerator + n * this.denominator, this.denominator);
    }

    // --- Вычитание ---
    public FractionFour minus(FractionFour other) {
        int newNum = this.numerator * other.denominator - other.numerator * this.denominator;
        int newDen = this.denominator * other.denominator;
        return new FractionFour(newNum, newDen);
    }

    public FractionFour minus(int n) {
        return new FractionFour(this.numerator - n * this.denominator, this.denominator);
    }

    // --- Умножение ---
    public FractionFour mul(FractionFour other) {
        return new FractionFour(this.numerator * other.numerator, this.denominator * other.denominator);
    }

    public FractionFour mul(int n) {
        return new FractionFour(this.numerator * n, this.denominator);
    }

    // --- Деление ---
    public FractionFour div(FractionFour other) {
        if (other.numerator == 0) {
            throw new ArithmeticException("Деление на ноль невозможно.");
        }
        return new FractionFour(this.numerator * other.denominator, this.denominator * other.numerator);
    }

    public FractionFour div(int n) {
        return new FractionFour(this.numerator, this.denominator * n);
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}