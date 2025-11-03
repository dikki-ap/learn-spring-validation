package dikki_dev.learn_spring_validation;

import dikki_dev.learn_spring_validation.data.Foo;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

@SpringBootTest
public class PalindromeTest {

    @Autowired
    private Validator validator;

    @Test
    void testPalindromeFail(){
        Set<ConstraintViolation<Foo>> constraintViolations = validator.validate(new Foo("Dikki"));
        Assertions.assertFalse(constraintViolations.isEmpty());
        Assertions.assertEquals(1, constraintViolations.size());
    }

    @Test
    void testPalindromeSuccess(){
        Set<ConstraintViolation<Foo>> constraintViolations = validator.validate(new Foo("kodok"));
        Assertions.assertTrue(constraintViolations.isEmpty());
    }

    @Test
    void testPalindromeMessage(){
        Set<ConstraintViolation<Foo>> constraintViolations = validator.validate(new Foo("Dikki"));

        String message = constraintViolations.stream().findFirst().get().getMessage();

        Assertions.assertEquals("Data bukan Palindrome", message);
    }
}
