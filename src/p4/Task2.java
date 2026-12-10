package p4;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

sealed abstract class Document permits TextDocument, SpreadsheetDocument, PresentationDocument {
    private final String title;
    private final String author;
    private final LocalDate lastModified;

    protected Document(String title, String author, LocalDate lastModified) {
        this.title = title;
        this.author = author;
        this.lastModified = lastModified;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public LocalDate getLastModified() { return lastModified; }

    public abstract String getDescription();
    public abstract String getSizeDescription();

    @Override
    public String toString() {
        return "title='" + title + "', author='" + author + "', lastModified=" + lastModified;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Document d = (Document) o;
        return Objects.equals(title, d.title)
                && Objects.equals(author, d.author)
                && Objects.equals(lastModified, d.lastModified);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, lastModified);
    }
}

final class TextDocument extends Document {
    private final int wordCount;
    private final int pageCount;

    public TextDocument(String title, String author, LocalDate lastModified, int wordCount, int pageCount) {
        super(title, author, lastModified);
        this.wordCount = wordCount;
        this.pageCount = pageCount;
    }

    @Override
    public String getDescription() {
        return String.format("Текст \"%s\" (%s, %s) — %d стр., %d слов",
                getTitle(), getAuthor(), getLastModified(), pageCount, wordCount);
    }

    @Override
    public String getSizeDescription() {
        return String.format(Locale.US, "Размер: %.2f КБ", pageCount * 12 + wordCount * 0.01);
    }

    @Override
    public String toString() {
        return "TextDocument{" + super.toString() + ", words=" + wordCount + ", pages=" + pageCount + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        TextDocument that = (TextDocument) o;
        return wordCount == that.wordCount && pageCount == that.pageCount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), wordCount, pageCount);
    }
}

final class SpreadsheetDocument extends Document {
    private final int sheetCount;
    private final int rowCount;

    public SpreadsheetDocument(String title, String author, LocalDate lastModified, int sheetCount, int rowCount) {
        super(title, author, lastModified);
        this.sheetCount = sheetCount;
        this.rowCount = rowCount;
    }

    @Override
    public String getDescription() {
        return String.format("Таблица \"%s\" (%s, %s) — %d листов, %d строк",
                getTitle(), getAuthor(), getLastModified(), sheetCount, rowCount);
    }

    @Override
    public String getSizeDescription() {
        return String.format(Locale.US, "Размер: %.2f КБ", sheetCount * 25 + rowCount * 0.2);
    }

    @Override
    public String toString() {
        return "SpreadsheetDocument{" + super.toString() + ", sheets=" + sheetCount + ", rows=" + rowCount + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        SpreadsheetDocument that = (SpreadsheetDocument) o;
        return sheetCount == that.sheetCount && rowCount == that.rowCount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), sheetCount, rowCount);
    }
}

final class PresentationDocument extends Document {
    private final int slideCount;
    private final boolean hasAnimations;

    public PresentationDocument(String title, String author, LocalDate lastModified, int slideCount, boolean hasAnimations) {
        super(title, author, lastModified);
        this.slideCount = slideCount;
        this.hasAnimations = hasAnimations;
    }

    @Override
    public String getDescription() {
        return String.format("Презентация \"%s\" (%s, %s) — %d слайдов, %s",
                getTitle(), getAuthor(), getLastModified(), slideCount,
                hasAnimations ? "с анимациями" : "без анимаций");
    }

    @Override
    public String getSizeDescription() {
        return String.format(Locale.US, "Размер: %.2f КБ", slideCount * 150.0 + (hasAnimations ? 500 : 0));
    }

    @Override
    public String toString() {
        return "PresentationDocument{" + super.toString() + ", slides=" + slideCount + ", animations=" + hasAnimations + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        PresentationDocument that = (PresentationDocument) o;
        return slideCount == that.slideCount && hasAnimations == that.hasAnimations;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), slideCount, hasAnimations);
    }
}

public class Task2 {
    public static void main(String[] args) {
        Document text = new TextDocument("ТЗ", "Иван Петров", LocalDate.of(2026, 11, 15), 2500, 10);
        Document sheet = new SpreadsheetDocument("Бюджет", "Анна Смирнова", LocalDate.of(2026, 12, 1), 4, 1200);
        Document pres = new PresentationDocument("Итоги", "Олег Соколов", LocalDate.of(2026, 12, 5), 18, true);

        for (Document doc : List.of(text, sheet, pres)) {
            System.out.println(doc.getDescription() + " | " + doc.getSizeDescription());
            System.out.println("  " + doc);
        }

        Document textCopy = new TextDocument("ТЗ", "Иван Петров", LocalDate.of(2026, 11, 15), 2500, 10);
        System.out.println("\nequals(copy): " + text.equals(textCopy));
        System.out.println("hashCode ==: " + (text.hashCode() == textCopy.hashCode()));
        System.out.println("equals(sheet): " + text.equals(sheet));
    }
}