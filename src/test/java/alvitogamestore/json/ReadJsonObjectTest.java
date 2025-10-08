package alvitogamestore.json;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class ReadJsonObjectTest {
    @Test
    void readValue() {
        ObjectMapper objectMapper = new ObjectMapper();
        
        Path path = Path.of("example.json");
        try (Reader reader = Files.newBufferedReader(path)) {
            Map<String, Object> user = objectMapper.readValue(reader, new TypeReference<Map<String, Object>>() {
            });

            Assertions.assertEquals(22, user.get("age"));
            Assertions.assertEquals("alvitom_", user.get("username"));
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }
}
