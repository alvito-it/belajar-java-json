package alvitogamestore.json;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class CreateJsonArrayTest {
    private ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void create() throws JsonProcessingException {
        List<String> hobbies = List.of("Gaming", "Movie", "Coding", "Sport", "Reading");

        String json = objectMapper.writeValueAsString(hobbies);

        System.out.println(json);
    }

    @Test
    void createFile() {
        List<String> hobbies = List.of("Gaming", "Movie", "Coding", "Sport", "Reading");

        Path path = Path.of("hobbies.json");
        try (Writer writer = Files.newBufferedWriter(path)) {
            objectMapper.writeValue(writer, hobbies);
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }

    @Test
    void createArrayOfObject() {
        List<Map<String, Object>> persons = List.of(
                Map.of(
                        "firstName", "Muhammad Alvito",
                        "lastName", "Madisyahputra",
                        "age", 22,
                        "married", false
                ),
                Map.of(
                        "firstName", "Muhammad Rizky",
                        "lastName", "Putramadiansyah",
                        "age", 25,
                        "married", false
                )
        );

        Path path = Path.of("persons.json");
        try (Writer writer = Files.newBufferedWriter(path)) {
            objectMapper.writeValue(writer, persons);
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }
}
