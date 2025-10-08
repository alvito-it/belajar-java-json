package alvitogamestore.json;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreateJsonObjectTest {
    private ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void writeValueAsString() throws JsonProcessingException {
        Map<String, Object> user = new HashMap<>();
        user.put("username", "alvitom_");
        user.put("email", "muhammadalvito23@gmail.com");
        user.put("fullName", "Muhammad Alvito Madisyahputra");
        user.put("age", 22);
        user.put("married", false);
        user.put("address", Map.of(
                "street", "Jl. Pinang 2",
                "city", "Bekasi",
                "country", "Indonesia"
        ));
        user.put("hobbies", List.of("Gaming", "Movie", "Coding", "Sport", "Reading"));

        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(user);

        System.out.println(json);
    }

    @Test
    void writeValue() {
        Map<String, Object> user = new HashMap<>();
        user.put("username", "alvitom_");
        user.put("email", "muhammadalvito23@gmail.com");
        user.put("fullName", "Muhammad Alvito Madisyahputra");
        user.put("age", 22);
        user.put("married", false);
        user.put("address", Map.of(
                "street", "Jl. Pinang 2",
                "city", "Bekasi",
                "country", "Indonesia"
        ));
        user.put("hobbies", List.of("Gaming", "Movie", "Coding", "Sport", "Reading"));

        Path path = Path.of("example.json");
        try (Writer writer = Files.newBufferedWriter(path)) {
            objectMapper.writeValue(writer, user);
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }

    @Test
    void writeValueAsBytes() throws JsonProcessingException {
        Map<String, Object> user = new HashMap<>();
        user.put("username", "alvitom_");
        user.put("email", "muhammadalvito23@gmail.com");
        user.put("fullName", "Muhammad Alvito Madisyahputra");
        user.put("age", 22);
        user.put("married", false);
        user.put("address", Map.of(
                "street", "Jl. Pinang 2",
                "city", "Bekasi",
                "country", "Indonesia"
        ));
        user.put("hobbies", List.of("Gaming", "Movie", "Coding", "Sport", "Reading"));

        byte[] bytes = objectMapper.writeValueAsBytes(user);

        System.out.println(Arrays.toString(bytes));
    }
}
