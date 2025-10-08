package alvitogamestore.json;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class ReadJsonArrayTest {
    private ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void readValue() {
        Path path = Path.of("persons.json");
        try (Reader reader = Files.newBufferedReader(path)) {
            List<Map<String, Object>> persons = objectMapper.readValue(reader, new TypeReference<>() {
            });

            Assertions.assertEquals("Muhammad Alvito", persons.get(0).get("firstName"));
            Assertions.assertEquals(25, persons.get(1).get("age"));
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }
}
