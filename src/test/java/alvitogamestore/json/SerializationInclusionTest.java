package alvitogamestore.json;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SerializationInclusionTest {
    @Test
    void example() {
//        Address address = new Address();
//        address.setStreet("Jl. Pinang 2");
//        address.setCity("Bekasi");
//        address.setCountry("Indonesia");

        Person person1 = new Person();
        person1.setId("1");
        person1.setName("Alvito");
//        person1.setHobbies(List.of("Gaming", "Movie", "Coding", "Sport", "Reading"));
//        person1.setAddress(address);

        Person person2 = new Person();
        person2.setId("2");
        person2.setName("Eky");
//        person2.setHobbies(List.of("Travelling", "Movie", "Content", "Sport", "Music"));
//        person2.setAddress(address);

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);

        List<Person> persons = List.of(person1, person2);

        Path path = Path.of("persons4.json");
        try (Writer writer = Files.newBufferedWriter(path)) {
            objectMapper.writeValue(writer, persons);
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }
}
