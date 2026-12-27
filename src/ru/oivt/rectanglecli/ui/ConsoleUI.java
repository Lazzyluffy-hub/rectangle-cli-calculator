package ru.oivt.rectanglecli.ui;

import ru.oivt.rectanglecli.model.shapes.Rectangle;
import ru.oivt.rectanglecli.util.InputUtils;
import java.util.Scanner;

public class ConsoleUI {
    private Scanner sc = new Scanner(System.in);
    private Rectangle rect;

    public void run() {
        System.out.println("=== Калькулятор прямоугольника ===");
        rect = readRectangle();

        boolean running = true;
        while (running) {
            System.out.println("\n--- МЕНЮ ---");
            System.out.printf("Текущий: a=%.2f, b=%.2f%n", rect.getA(), rect.getB());
            System.out.println("1) Периметр");
            System.out.println("2) Площадь");
            System.out.println("3) Диагональ");
            System.out.println("4) Длина описанной окружности");
            System.out.println("5) Ввести новые параметры");
            System.out.println("6) Выход");

            int choice = InputUtils.readInt(sc, "Выберите пункт: ");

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
                System.out.printf("Длина описанной окружности = %.2f%n", rect.circumscribeCircle());
                InputUtils.pause(sc);
            } else if (choice == 5) {
                rect = readRectangle();
            } else if (choice == 6) {
                running = false;
            } else {
                System.out.println("Неверный пункт меню. Повторите ввод.");
            }
        }

        System.out.println("До свидания!");
    }

    private Rectangle readRectangle() {
        System.out.println("Что создаём?");
        System.out.println("1) Прямоугольник (конструктор Rectangle(a, b))");
        System.out.println("2) Квадрат (конструктор Rectangle(side) -> this(side, side))");

        int type = InputUtils.readInt(sc, "Ваш выбор: ");

        if (type == 2) {
            double side = InputUtils.readPositiveDouble(sc, "Введите сторону квадрата: ");
            try {
                return new Rectangle(side);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка конструктора: " + e.getMessage());
                return readRectangle();
            }
        } else {
            double a = InputUtils.readPositiveDouble(sc, "Введите сторону a: ");
            double b = InputUtils.readPositiveDouble(sc, "Введите сторону b: ");
            try {
                return new Rectangle(a, b);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка конструктора: " + e.getMessage());
                return readRectangle();
            }
        }
    }
}
