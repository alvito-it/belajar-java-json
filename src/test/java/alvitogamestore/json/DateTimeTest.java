package alvitogamestore.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class DateTimeTest {
    private ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void millis() {
        Address address = new Address();
        address.setStreet("Jl. Pinang 2");
        address.setCity("Bekasi");
        address.setCountry("Indonesia");

        Person person1 = new Person();
        person1.setId("1");
        person1.setName("Alvito");
        person1.setHobbies(List.of("Gaming", "Movie", "Coding", "Sport", "Reading"));
        person1.setAddress(address);
        person1.setCreatedAt(new Date());
        person1.setUpdatedAt(new Date());

        Person person2 = new Person();
        person2.setId("2");
        person2.setName("Eky");
        person2.setHobbies(List.of("Travelling", "Movie", "Content", "Sport", "Music"));
        person2.setAddress(address);
        person2.setCreatedAt(new Date());
        person2.setUpdatedAt(new Date());

        objectMapper.configure(SerializationFeature.INDENT_OUTPUT, true);

        List<Person> persons = List.of(person1, person2);

        Path path = Path.of("persons5.json");
        try (Writer writer = Files.newBufferedWriter(path)) {
            objectMapper.writeValue(writer, persons);
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }

    @Test
    void formatter() {
        Address address = new Address();
        address.setStreet("Jl. Pinang 2");
        address.setCity("Bekasi");
        address.setCountry("Indonesia");

        Person person1 = new Person();
        person1.setId("1");
        person1.setName("Alvito");
        person1.setHobbies(List.of("Gaming", "Movie", "Coding", "Sport", "Reading"));
        person1.setAddress(address);
        person1.setCreatedAt(new Date());
        person1.setUpdatedAt(new Date());

        Person person2 = new Person();
        person2.setId("2");
        person2.setName("Eky");
        person2.setHobbies(List.of("Travelling", "Movie", "Content", "Sport", "Music"));
        person2.setAddress(address);
        person2.setCreatedAt(new Date());
        person2.setUpdatedAt(new Date());

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        objectMapper.configure(SerializationFeature.INDENT_OUTPUT, true)
                .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
                .setDateFormat(dateFormat);

        List<Person> persons = List.of(person1, person2);

        Path path = Path.of("persons5.json");
        try (Writer writer = Files.newBufferedWriter(path)) {
            objectMapper.writeValue(writer, persons);
        } catch (IOException e) {
            Assertions.fail(e);
        }
    }
}
