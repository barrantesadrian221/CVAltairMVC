package edu.CVModeloVC.config;

import edu.CVModeloVC.entity.Alumno;
import edu.CVModeloVC.repository.AlumnoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

/**
 * Carga cuentas ficticias en la base H2 en memoria cuando se activa el perfil demo.
 * Esta configuración no se ejecuta con el perfil normal de MySQL.
 */
@Configuration
@Profile("demo")
public class DemoDataConfig {

    /**
     * Registra el inicializador que crea las cuentas de demostración al arrancar.
     *
     * @param alumnoRepository repositorio que persiste los alumnos en la base activa
     * @param passwordEncoder codificador usado para no guardar contraseñas sin hash
     * @return tarea de inicialización ejecutada por Spring Boot al iniciar
     */
    @Bean
    CommandLineRunner crearAlumnosDemo(
            AlumnoRepository alumnoRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (alumnoRepository.count() > 0) {
                return;
            }

            guardarAlumno(
                    alumnoRepository,
                    passwordEncoder,
                    "Ana",
                    "Demo",
                    "ana.demo@example.test",
                    "DEMO000001",
                    "demo-ss-001",
                    "demo123"
            );
            guardarAlumno(
                    alumnoRepository,
                    passwordEncoder,
                    "Bruno",
                    "Demo",
                    "bruno.demo@example.test",
                    "DEMO000002",
                    "demo-ss-002",
                    "demo123"
            );
            guardarAlumno(
                    alumnoRepository,
                    passwordEncoder,
                    "Carla",
                    "Demo",
                    "carla.demo@example.test",
                    "DEMO000003",
                    "demo-ss-003",
                    "demo123"
            );
        };
    }

    /**
     * Construye y guarda una cuenta ficticia con su contraseña codificada.
     *
     * @param alumnoRepository repositorio donde se guarda la cuenta
     * @param passwordEncoder codificador BCrypt utilizado para la contraseña
     * @param nombre nombre de demostración
     * @param apellidos apellidos de demostración
     * @param email correo utilizado para iniciar sesión
     * @param dni identificador ficticio único dentro del conjunto demo
     * @param numeroSeguridadSocial identificador ficticio único del alumno
     * @param password contraseña de demostración en texto antes de codificarla
     */
    private void guardarAlumno(
            AlumnoRepository alumnoRepository,
            PasswordEncoder passwordEncoder,
            String nombre,
            String apellidos,
            String email,
            String dni,
            String numeroSeguridadSocial,
            String password
    ) {
        Alumno alumno = new Alumno(
                null,
                nombre,
                apellidos,
                dni,
                email,
                numeroSeguridadSocial,
                false,
                LocalDate.of(2000, 1, 1),
                passwordEncoder.encode(password)
        );
        alumnoRepository.save(alumno);
    }
}
