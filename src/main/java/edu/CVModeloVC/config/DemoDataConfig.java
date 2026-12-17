package edu.CVModeloVC.config;

import edu.CVModeloVC.entity.Alumno;
import edu.CVModeloVC.repository.AlumnoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

/** Carga cuentas ficticias en la base H2 al activar el perfil demo. */
@Configuration
@Profile("demo")
public class DemoDataConfig {

    @Bean
    CommandLineRunner crearAlumnosDemo(
            AlumnoRepository alumnoRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            guardarAlumnoSiNoExiste(
                    alumnoRepository,
                    passwordEncoder,
                    "Ana",
                    "Demo",
                    "ana.demo@example.test",
                    "600000001",
                    false,
                    "DEMO000001",
                    "demo-ss-001",
                    "demo123"
            );
            guardarAlumnoSiNoExiste(
                    alumnoRepository,
                    passwordEncoder,
                    "Impre",
                    "Decible",
                    "impre.decible@gmail.com",
                    "603406012",
                    true,
                    "DEMO000002",
                    "demo-ss-002",
                    "1234"
            );
            guardarAlumnoSiNoExiste(
                    alumnoRepository,
                    passwordEncoder,
                    "Carla",
                    "Demo",
                    "carla.demo@example.test",
                    "600000003",
                    true,
                    "DEMO000003",
                    "demo-ss-003",
                    "demo123"
            );
        };
    }

    private void guardarAlumnoSiNoExiste(
            AlumnoRepository alumnoRepository,
            PasswordEncoder passwordEncoder,
            String nombre,
            String apellidos,
            String email,
            String telefono,
            boolean tutorialCompletado,
            String dni,
            String numeroSeguridadSocial,
            String password
    ) {
        if (alumnoRepository.existsByEmail(email)) {
            return;
        }

        Alumno alumno = new Alumno(
                null,
                nombre,
                apellidos,
                dni,
                email,
                numeroSeguridadSocial,
                tutorialCompletado,
                LocalDate.of(2000, 1, 1),
                passwordEncoder.encode(password),
                telefono
        );
        alumnoRepository.save(alumno);
    }
}
