package p4;

import java.time.LocalDate;
import java.util.Locale;

public class Task4 {
    public static void main(String[] args) {
        Document[] documents = {
                new TextDocument("Техническое задание", "Иван Петров", LocalDate.of(2026, 11, 15), 2500, 10),
                new TextDocument("Договор поставки", "Мария Козлова", LocalDate.of(2026, 11, 20), 1400, 6),
                new SpreadsheetDocument("Бюджет 2026", "Анна Смирнова", LocalDate.of(2026, 12, 1), 4, 1200),
                new SpreadsheetDocument("Учёт склада", "Дмитрий Волков", LocalDate.of(2026, 12, 3), 2, 850),
                new PresentationDocument("Итоги года", "Олег Соколов", LocalDate.of(2026, 12, 5), 18, true),
                new PresentationDocument("План на 2027", "Елена Морозова", LocalDate.of(2026, 12, 8), 12, false)
        };

        double totalSizeKb = 0;

        for (Document doc : documents) {
            String sizeInfo = doc.getSizeDescription();
            System.out.println(doc.getDescription() + " | " + sizeInfo);
            System.out.println("  toString(): " + doc);

            // Убираем всё, кроме цифр, точки и запятой, и переводим в double
            String numberStr = sizeInfo.replaceAll("[^0-9.,]", "").replace(',', '.');
            totalSizeKb += Double.parseDouble(numberStr);
        }

        System.out.printf(Locale.US, "\nОбщий объём всех документов (%d шт.): %.2f КБ (%.2f МБ)%n",
                documents.length, totalSizeKb, totalSizeKb / 1024.0);
    }
}