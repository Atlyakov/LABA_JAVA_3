package ru.Atlyakov.point;

public class PointClone implements Cloneable {
    private final double x;
    private final double y;

    public PointClone(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    @Override
    public PointClone clone() {
        try {
            return (PointClone) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Клонирование PointClone должно поддерживаться", e);
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointClone other)) {
            return false;
        }
        return Double.compare(this.x, other.x) == 0
                && Double.compare(this.y, other.y) == 0;
    }

    @Override
    public String toString() {
        return "{" + x + ";" + y + "}";
    }
}
