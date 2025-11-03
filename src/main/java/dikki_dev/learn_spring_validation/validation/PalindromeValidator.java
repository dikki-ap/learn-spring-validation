package dikki_dev.learn_spring_validation.validation;

import dikki_dev.learn_spring_validation.helper.StringHelper;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;


// Membuat Custom Validator Constrainnt dari "@Palindrome" yang dibuat
// Kita bisa menambahkan @Component, tetapi tidak wajib
// Karena Spring akan menganggap Class ini sebagai Bean juga karena menggunakan ConstraintValidator
public class PalindromeValidator implements ConstraintValidator<Palindrome, String> {

    // Karena Class ini dianggap sebagai Bean, maka kita bisa melakukan DI untuk memanggil "StringHelper" class yang dibuat
    @Autowired
    private StringHelper stringHelper;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        return stringHelper.IsPalindrome(value);
    }
}
