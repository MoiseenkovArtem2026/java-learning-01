import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void shouldLoadStudentsFromJson() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        List<Student> students;

        try (InputStream in = StudentTest.class.getResourceAsStream("/students.json")) {
            assertNotNull(in, "Файл students.json не найден");

            students = mapper.readValue(in, new TypeReference<List<Student>>() {
            });
        }

        assertFalse(students.isEmpty());

        for (Student student : students) {
            assertNotNull(student.name);
            assertNotNull(student.books);
            assertTrue(student.books.size() >= 5);
        }
    }
}