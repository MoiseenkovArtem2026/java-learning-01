import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void shouldReturnFirstYearAfter2000() throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        List<Student> students;

        try (InputStream in = MainTest.class.getResourceAsStream("/students.json")) {
            assertNotNull(in);

            students = mapper.readValue(
                    in,
                    new TypeReference<List<Student>>() {}
            );
        }

        Optional<Integer> result = Main.findYear(students);

        assertEquals(Optional.of(2005), result);
    }

    @Test
    void shouldReturnEmptyWhenThereAreNoBooksAfter2000() {
        Student student = new Student();
        student.name = "Тестовый студент";

        Book book = new Book();
        book.title = "Старая книга";
        book.pages = 100;
        book.year = 1990;

        student.books = List.of(book);

        Optional<Integer> result = Main.findYear(List.of(student));

        assertTrue(result.isEmpty());
    }
}