import java.util.Objects;

public class Book {
    public String title;
    public int pages;
    public int year;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;

        return Objects.equals(title, book.title) && pages == book.pages && year == book.year;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, pages, year);
    }
}
