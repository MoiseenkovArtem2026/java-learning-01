import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        List<Student> students;
        try (InputStream in = Main.class.getResourceAsStream("/students.json")) {
            if (in == null) throw new IllegalStateException("students.json не найден");
            students = mapper.readValue(in, new TypeReference<List<Student>>() {
            });
        }
    }

    static Optional<Integer> findYear(List<Student> students) {
        return students.stream()
                .peek(System.out::println)
                .flatMap(s -> s.books.stream())
                .sorted(Comparator.comparingInt(b -> b.pages))
                .distinct()
                .filter(b -> b.year > 2000)
                .limit(3)
                .map(b -> b.year)
                .findFirst();
    }
}

