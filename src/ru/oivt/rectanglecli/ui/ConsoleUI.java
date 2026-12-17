package ru.oivt.rectanglecli.ui;

import ru.oivt.rectanglecli.model.shapes.RectangleShape;
import ru.oivt.rectanglecli.util.InputUtils;
import java.util.Scanner;

public class ConsoleUI {
    // Точность для сравнения сторон
    private static double EPS = 1e-9;
    // Сканер для ввода
    private Scanner sc = new Scanner(System.in);
    // Текущий прямоугольник
    private RectangleShape rect;

    public void run() {
        System.out.println("=== Калькулятор прямоугольника ===");
        rect = readRectangle(); // Просим ввести стороны

        boolean running = true;
        while (running) {
            System.out.println("\n--- МЕНЮ ---");
            System.out.printf("Текущий: a=%.2f, b=%.2f%n", rect.getSideA(), rect.getSideB());
            System.out.println("1) Периметр");
            System.out.println("2) Площадь");
            System.out.println("3) Диагональ");
            System.out.println("4) Длина описанной окружности");
            System.out.println("5) Ввести новые параметры");
            System.out.println("6) Выход");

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
                System.out.printf("Длина описанной окружности = %.2f%n", rect.circumscribeCircle());
                InputUtils.pause(sc);
            } else if (choice == 5) {
                rect = readRectangle(); // Пересоздаем прямоугольник
            } else if (choice == 6) {
                running = false; // Выход из цикла
            } else {
                System.out.println("Неверный пункт меню. Повторите ввод.");
            }
        }
        
        System.out.println("До свидания!");
    }

    private RectangleShape readRectangle() {
        double a = InputUtils.readPositiveDouble(sc, "Введите сторону a: ");
        double b = InputUtils.readPositiveDouble(sc, "Введите сторону b: ");
        return new RectangleShape(a, b);
    }
}