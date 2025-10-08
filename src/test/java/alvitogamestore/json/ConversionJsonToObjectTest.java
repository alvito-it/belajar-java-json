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

public class ConversionJsonToObjectTest {
    @Test
    void example() {
        ObjectMapper objectMapper = new ObjectMapper();

        Path path = Path.of("persons2.json");
        try (Reader reader = Files.newBufferedReader(path)) {
            List<Person> persons = objectMapper.readValue(reader, new TypeReference<>() {
            });

            Assertions.assertEquals("Alvito", persons.get(0).getName());
            Assertions.assertEquals("Travelling", persons.get(1).getHobbies().get(0));
            Assertions.assertEquals("Bekasi", persons.get(0).getAddress().getCity());
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }
}
