package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Main {

    public static void main(String[] args) {
        String fileName = "28140.txt"; // для доступа к файлу в resources
        int s = 0;
        List<Integer> data = new ArrayList<>();

        // Чтобы прочитать файл из ресурсов
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(Objects.requireNonNull(Main.class.getClassLoader().getResourceAsStream(fileName))))) {

            // первая строка это лимит s
            String firstLine = reader.readLine();
            if (firstLine != null && !firstLine.isEmpty()) {
                String[] parts = firstLine.trim().split("\\s+");
                s = Integer.parseInt(parts[0]);
            } else {
                throw new FileReadException("пустой файл");
            }

            // остальные строки это числа
            String line;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    // берем только первое число если их несколько
                    String[] parts = trimmed.split("\\s+");
                    if (!parts[0].isEmpty()) {
                        data.add(Integer.parseInt(parts[0]));
                    }
                }
            }
        } catch (IOException e) {
            Debugger.log("Ошибка чтения: " + e.getMessage());
            return;
        } catch (NullPointerException e) {
            Debugger.log("Файл не найден: " + e.getMessage());
            return;
        } catch (FileReadException e) {
            Debugger.log("Ошибка данных: " + e.getMessage());
            return;
        }

        // сортируем по возрастанию
        Collections.sort(data);

        int summa = 0;
        int count = 0;

        // первый проход набираем сколько влезет
        Debugger.log("Набираем сумму");
        for (int i = 0; i < data.size(); i++) {
            if (summa + data.get(i) > s) {
                break;
            }
            summa += data.get(i);
            count++;
        }

        System.out.println(count); // выводим количество

        int zapas = s - summa; // сколько осталось места
        int itog = 0;

        // второй проход ищем замену последнему элементу на самый большой возможный
        Debugger.log("Ищем замену");
        if (count > 0) {
            int lastAddedValue = data.get(count - 1); // последний который взяли

            for (int i = 0; i < data.size(); i++) {
                // если разница между новым и старым меньше запаса то меняем
                if (data.get(i) - lastAddedValue <= zapas) {
                    itog = data.get(i);
                }
            }
            System.out.println(itog); // выводим максимальный элемент
        } else {
            System.out.println(0);
        }

        Debugger.log("Конец");
    }
}