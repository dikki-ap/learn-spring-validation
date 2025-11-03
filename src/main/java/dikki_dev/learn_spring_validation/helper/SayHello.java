package dikki_dev.learn_spring_validation.helper;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import java.util.Set;

/*/
    - Wajib menambahkan "@Validated" terhadap Class yang ingin dicek semua "Method" yang memiliki Validationnya
    - Karena ValidationAutoConfiguration Class dari Spring akan mencari Class yang menggunakan @Validated Annotation
    - Dan nantinya Spring akan melihat semua method yang menggunakan Validation
 */
@Validated
@Component
public class SayHello {

    public String sayHello(@NotBlank String name){
        return "Hello " + name; // Otomatis akan throw "ConstraintViolationException" jika salah
    }

    /*
    Jika tidak menggunakan @Validated (Manual check Validation di Method) wajib melakukan DI seperti ini

    -- CODE --
    @Autowired
    private Validator validator;

    public String sayHello(@NotBlank String name){
        Set<ConstraintViolation<String>> constraintViolations = validator.validate(name);
        if(!constraintViolations.isEmpty()){
            throw new ConstraintViolationException(constraintViolations);
        }
    }

      */
}
