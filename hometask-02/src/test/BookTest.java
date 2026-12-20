import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void booksWithSameFieldsShouldBeEqual() {
        Book book1 = new Book();
        book1.title = "Война и мир";
        book1.pages = 1300;
        book1.year = 1869;

        Book book2 = new Book();
        book2.title = "Война и мир";
        book2.pages = 1300;
        book2.year = 1869;

        assertEquals(book1, book2);
        assertEquals(book1.hashCode(), book2.hashCode());
    }

    @Test
    void booksWithDifferentFieldsShouldNotBeEqual() {
        Book book1 = new Book();
        book1.title = "Война и мир";
        book1.pages = 1300;
        book1.year = 1869;

        Book book2 = new Book();
        book2.title = "Война и мир";
        book2.pages = 1200;
        book2.year = 1869;

        assertNotEquals(book1, book2);
    }
}