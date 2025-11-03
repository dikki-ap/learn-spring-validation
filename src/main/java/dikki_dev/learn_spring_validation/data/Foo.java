package dikki_dev.learn_spring_validation.data;

import dikki_dev.learn_spring_validation.validation.Palindrome;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Foo {

    // Membuat contoh Class dengan property HARUS PALINDROME
    @Palindrome
    private String bar;
}
