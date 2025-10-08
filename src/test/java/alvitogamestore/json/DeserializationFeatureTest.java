package alvitogamestore.json;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DeserializationFeatureTest {
    @Test
    void example() {
        ObjectMapper objectMapper = new ObjectMapper()
                .configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES, true)
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                .configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true);

        Path path = Path.of("persons2.json");
        try (Reader reader = Files.newBufferedReader(path)) {
            List<Person> persons = objectMapper.readValue(reader, new TypeReference<>() {
            });

            Assertions.assertEquals("1", persons.get(0).getId());
            Assertions.assertEquals("Eky", persons.get(1).getName());
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }
}
