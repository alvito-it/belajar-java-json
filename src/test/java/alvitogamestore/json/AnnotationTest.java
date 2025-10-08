package alvitogamestore.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Date;
import java.util.List;

public class AnnotationTest {
    @Test
    void example() {
        Address address = new Address();
        address.setStreet("Jl. Pinang 2");
        address.setCity("Bekasi");
        address.setCountry("Indonesia");

        Person person = new Person();
        person.setId("1");
        person.setName("Alvito");
        person.setFullName("Muhammad Alvito Madisyahputra");
        person.setPassword("RAHASIA123");
        person.setHobbies(List.of("Gaming", "Movie", "Coding", "Sport", "Reading"));
        person.setAddress(address);
        person.setCreatedAt(new Date());
        person.setUpdatedAt(new Date());

        ObjectMapper objectMapper = new ObjectMapper();

        objectMapper.configure(SerializationFeature.INDENT_OUTPUT, true);

        Path path = Path.of("persons6.json");
        try (Writer writer = Files.newBufferedWriter(path)) {
            objectMapper.writeValue(writer, person);
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }
}
