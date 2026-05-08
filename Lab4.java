import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Lab4 {
    public static void main(String[] args) {
        System.out.println("Розробник: Ремiнний Олексiй, група Бст-F2-25-1-ПI, НАУ\n");

        Scanner scanner = new Scanner(System.in);

        // 1. Введення шляхів до файлів з клавіатури
        System.out.print("Введiть iм'я або шлях до вхiдного файлу (наприклад, input.txt): ");
        String inputFileName = scanner.nextLine();

        System.out.print("Введiть iм'я або шлях до файлу результату (наприклад, output.txt): ");
        String outputFileName = scanner.nextLine();

        System.out.println("\n--- Початок обробки ---");

        // Використовуємо TreeMap для автоматичного сортування літер за алфавітом
        Map<Character, Integer> letterFrequency = new TreeMap<>();

        // 2. Відкриваємо та читаємо вихідний файл
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFileName))) {
            System.out.println("Статус: Вхiдний файл '" + inputFileName + "' успiшно вiдкрито для читання.");
            
            String line;
            while ((line = reader.readLine()) != null) {
                // Переводимо весь рядок у нижній регістр, щоб 'А' і 'а' рахувалися разом
                line = line.toLowerCase();
                
                // Проходимо по кожному символу в рядку
                for (char c : line.toCharArray()) {
                    // Перевіряємо, чи є символ літерою (ігноруємо пробіли, цифри, коми тощо)
                    if (Character.isLetter(c)) {
                        // Якщо літера вже є в мапі, збільшуємо лічильник, якщо ні - додаємо зі значенням 1
                        letterFrequency.put(c, letterFrequency.getOrDefault(c, 0) + 1);
                    }
                }
            }
            System.out.println("Статус: Данi з файлу прочитано та проаналiзовано.");

        } catch (FileNotFoundException e) {
            System.out.println("ПОМИЛКА: Вхiдний файл не знайдено! Перевiрте правильнiсть iменi або шляху.");
            return; // Зупиняємо програму, бо немає що обробляти
        } catch (IOException e) {
            System.out.println("ПОМИЛКА: Виникла проблема при читаннi файлу.");
            return;
        }

        // 3. Записуємо результат в інший файл та виводимо на екран
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFileName))) {
            System.out.println("Статус: Результуючий файл '" + outputFileName + "' вiдкрито для запису.");
            
            writer.write("Частота появи лiтер у текстi:\n");
            writer.write("-----------------------------\n");
            
            System.out.println("\nРезультати аналiзу:");
            
            // Проходимо по всіх знайдених літерах та їх кількості
            for (Map.Entry<Character, Integer> entry : letterFrequency.entrySet()) {
                String resultStr = "Лiтера '" + entry.getKey() + "' зустрічається " + entry.getValue() + " разiв";
                
                // Записуємо у файл
                writer.write(resultStr + "\n");
                // Виводимо в консоль
                System.out.println(resultStr);
            }
            
            System.out.println("\nСтатус: Результати успiшно записано у файл.");

        } catch (IOException e) {
             System.out.println("ПОМИЛКА: Виникла проблема при записi у файл.");
        }

        System.out.println("--- Обробка завершена ---");
        scanner.close();
    }
}