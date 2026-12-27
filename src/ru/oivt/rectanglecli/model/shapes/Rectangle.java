package ru.oivt.rectanglecli.model.shapes;

public class Rectangle extends Shape {
    private static int createdCount = 0;
    private static final double MIN_SIDE = 0.0;

    static {
        System.out.println("[Инициализация 1] Статический блок Rectangle (один раз при загрузке класса)");
    }

    private double a;
    private double b;

    {
        createdCount++;
        System.out.println("[Инициализация 2] Блок инициализации экземпляра. Создан объект №" + createdCount);
    }

    public Rectangle(double side) {
        this(side, side);
        System.out.println("[Конструктор 4] Rectangle(side): квадрат со стороной " + side);
    }

    public Rectangle(double a, double b) {
        if (a <= MIN_SIDE || b <= MIN_SIDE) {
            throw new IllegalArgumentException(
                "Стороны должны быть > 0: a=" + a + ", b=" + b
            );
        }
        this.a = a;
        this.b = b;
        System.out.println("[Конструктор 3] Rectangle(a, b): a=" + this.a + ", b=" + this.b);
    }

    public double getA() { return a; }
    public double getB() { return b; }

    @Override
    public double area() {
        return a * b;
    }
    @Override
    public double perimeter() {
        return 2 * (a + b);
    }

    public double diagonal() {
        return Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
    }

    public double circumscribeCircle() {
        return Math.PI * diagonal();
    }

    public static int getCreatedCount() {
        return createdCount;
    }
}