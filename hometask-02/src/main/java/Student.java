import java.util.List;

public class Student {
    public String name;
    public List<Book> books;

    @Override
    public String toString() {
        return name + " - " + books.size() + " книг";
    }
}