package dikki_dev.learn_spring_validation.helper;

import org.springframework.stereotype.Component;

// Membuat Helper Class untuk mengecek "IsPalindrome(value)
@Component
public class StringHelper {

    public boolean IsPalindrome(String value){
        String reverse = new StringBuilder(value).reverse().toString();
        return value.equals(reverse);
    }
}
