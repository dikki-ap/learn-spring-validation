package dikki_dev.learn_spring_validation.properties;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Data
@AllArgsConstructor
@NoArgsConstructor

// Jika kita membuat @ConfigurationProperties dan @Validated dan belum di set nilainya
// Maka Aplikasi Spring tidak bisa berjalan jika nilai di "application.properties" belum di set berdasarkan prefixnya
@Validated
@ConfigurationProperties("database")
public class DatabaseProperties {

    @NotBlank
    private String username;

    @NotBlank
    private String password;
}
