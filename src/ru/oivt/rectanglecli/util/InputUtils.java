package ru.oivt.rectanglecli.util;

import java.util.Scanner;

public class InputUtils {

    private InputUtils() {
        // Запрещаем создание экземпляров
    }

    public static double readPositiveDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();// Читаем строку и убираем пробелы по краям
            
            try {
            	 // Пытаемся перевести строку в число
                double value = Double.parseDouble(input);
                // Проверяем, что оно больше нуля
                if (value <= 0) {
                    System.out.println("Ошибка: значение должно быть > 0.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
            	// Сюда мы попадаем, если Double.parseDouble не смог перевести строку
                System.out.println("Ошибка: введите корректное число.");
            }
        }
    }
    public static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }

    public static void pause(Scanner sc) {
        System.out.print("Нажмите Enter для продолжения...");
        sc.nextLine();
    }
}