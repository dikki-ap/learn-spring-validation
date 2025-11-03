package dikki_dev.learn_spring_validation.helper;


import jakarta.validation.constraints.NotBlank;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Validated
@Component
public class AnotherSayHello implements ISayHello {

    // Method ini aman digunakan karena "@NotBlank" Annotation dari Interface, bukan implementasi di Class ini
    @Override
    public String sayHello(String name) {
        return "Hello " + name;
    }

    /*
        - Jika membuat "Method Overriding" padahal di Interface tidak menggunakan "Validation" seperti @NotBlank
        - Method Override implementationnnya tidak boleh menggunakan "Validation" seperti @NotBlank

        SOLUSINYA MEMINDAHKAN SEMUA ANNOTATION KE INTERFACE
     */
//    @Override
//    public String sayHello(@NotBlank String name) {
//        return "Hello " + name;
//    }
}
