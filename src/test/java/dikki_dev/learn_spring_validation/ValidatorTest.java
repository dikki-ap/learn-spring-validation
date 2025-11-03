package dikki_dev.learn_spring_validation;

import dikki_dev.learn_spring_validation.data.Person;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

@SpringBootTest
public class ValidatorTest {

    // Spring sudah menyediakan Validator, tidak perlu membuat manual
    @Autowired
    private Validator validator;

    @Test
    void testPersonNotValid(){
        var person = new Person("", "");

        Set<ConstraintViolation<Person>> constraintViolations = validator.validate(person);
        Assertions.assertFalse(constraintViolations.isEmpty()); // Otomatis ada violations makanya tidak mungkin constraintViolations itu empty
        Assertions.assertEquals(2, constraintViolations.size()); // Pasti ada 2 violations berdasarkan @NotBlank di Person
    }

    @Test
    void testPersonValid(){
        var person = new Person("1", "Dikki");

        Set<ConstraintViolation<Person>> constraintViolations = validator.validate(person);
        Assertions.assertTrue(constraintViolations.isEmpty()); // Tidak ada violations karena "id" dan "name" diisi
    }
}
