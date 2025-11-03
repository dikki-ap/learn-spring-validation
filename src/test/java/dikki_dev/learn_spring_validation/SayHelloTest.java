package dikki_dev.learn_spring_validation;

import dikki_dev.learn_spring_validation.helper.SayHello;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SayHelloTest {

    @Autowired
    private SayHello sayHelloObject;

    @Test
    void testSuccess(){
        String message = sayHelloObject.sayHello("Dikki");
        Assertions.assertEquals("Hello Dikki", message);
    }

    @Test
    void testFail(){

        // Otomatis akan throws "ConstraintViolationException"
        Assertions.assertThrows(ConstraintViolationException.class, () -> {
           sayHelloObject.sayHello("");
        });
    }
}
