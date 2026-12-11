package edu.CVModeloVC.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Registra el algoritmo de codificación de contraseñas usado por los servicios.
 */
@Configuration
public class PasswordConfig {

    /**
     * Crea el codificador BCrypt que Spring inyecta donde se valida una contraseña.
     *
     * @return codificador que genera y verifica hashes BCrypt
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
