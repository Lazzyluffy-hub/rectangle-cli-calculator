package ru.oivt.rectanglecli.ui;

import ru.oivt.rectanglecli.model.Rectangle;
import ru.oivt.rectanglecli.util.InputUtils;
import java.util.Scanner;

public class ConsoleUI {
    // Точность для сравнения сторон
    private static final double EPS = 1e-9;
    // Сканер для ввода
    private final Scanner sc = new Scanner(System.in);
    // Текущий прямоугольник
    private Rectangle rect;

    public void run() {
        System.out.println("=== Калькулятор прямоугольника ===");
        rect = readRectangle(); // Просим ввести стороны

        boolean running = true;
        while (running) {
            // Выводим меню
            System.out.println("\n--- МЕНЮ ---");
            System.out.printf("Текущий: a=%.2f, b=%.2f%n", rect.getA(), rect.getB());
            System.out.println("1) Периметр");
            System.out.println("2) Площадь");
            System.out.println("3) Диагональ");
            System.out.println("4) Длина описанной окружности");
            System.out.println("5) Радиус вписанной окружности");
            System.out.println("6) Ввести новые параметры");
            System.out.println("7) Выход");

            int choice = InputUtils.readInt(sc, "Выберите пункт: ");

            // Обработка выбора
            if (choice == 1) {
                System.out.printf("Периметр = %.2f%n", rect.perimeter());
                InputUtils.pause(sc);
            } else if (choice == 2) {
                System.out.printf("Площадь = %.2f%n", rect.area());
                InputUtils.pause(sc);
            } else if (choice == 3) {
                System.out.printf("Диагональ = %.2f%n", rect.diagonal());
                InputUtils.pause(sc);
            } else if (choice == 4) {
                double d = rect.diagonal();
                double c = Math.PI * d;
                System.out.printf("Длина описанной окружности = %.2f%n", c);
                InputUtils.pause(sc);
            } else if (choice == 5) {
                // Проверяем, квадрат ли это
                if (Math.abs(rect.getA() - rect.getB()) < EPS) {
                    System.out.printf("Радиус вписанной окружности = %.2f%n", rect.inscribedCircleRadius());
                } else {
                    System.out.println("Вписанная окружность существует только для квадрата.");
                }
                InputUtils.pause(sc);
            } else if (choice == 6) {
                rect = readRectangle(); // Пересоздаем прямоугольник
            } else if (choice == 7) {
                running = false; // Выход из цикла
            } else {
                System.out.println("Неверный пункт меню. Повторите ввод.");
            }
        }
        
        System.out.println("До свидания!");
    }

    // Вспомогательный метод для ввода сторон
    private Rectangle readRectangle() {
        double a = InputUtils.readPositiveDouble(sc, "Введите сторону a: ");
        double b = InputUtils.readPositiveDouble(sc, "Введите сторону b: ");
        return new Rectangle(a, b);
    }
}