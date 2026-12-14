package edu.CVModeloVC.service.impl;

import edu.CVModeloVC.datos.perfil.AlumnoSesionDatos;
import edu.CVModeloVC.entity.Alumno;
import edu.CVModeloVC.repository.AlumnoRepository;
import edu.CVModeloVC.service.AlumnoService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementa consultas de alumnos y valida el inicio de sesión con BCrypt.
 */
@Service
@Transactional(readOnly = true)
public class AlumnoServiceImpl implements AlumnoService {

    private final AlumnoRepository alumnoRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Construye el servicio con sus dependencias de persistencia y seguridad.
     *
     * @param alumnoRepository acceso JPA a los alumnos registrados
     * @param passwordEncoder comparador de contraseñas BCrypt
     */
    public AlumnoServiceImpl(
            AlumnoRepository alumnoRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.alumnoRepository = alumnoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Busca un alumno por su identificador y devuelve solo datos de sesión.
     *
     * @param idAlumno identificador de la cuenta
     * @return datos mínimos si existe; vacío si no hay alumno con ese ID
     */
    @Override
    public Optional<AlumnoSesionDatos> buscarPorId(Long idAlumno) {
        return alumnoRepository.findById(idAlumno)
                .map(this::mapToDto);
    }

    /**
     * Busca una cuenta por email, ignorando espacios al principio y al final.
     *
     * @param email correo que identifica la cuenta
     * @return datos mínimos si se encuentra; vacío ante un email ausente o desconocido
     */
    @Override
    public Optional<AlumnoSesionDatos> buscarPorEmail(String email) {
        if (email == null || email.isBlank()) {
            return Optional.empty();
        }

        return alumnoRepository.findByEmail(email.trim())
                .map(this::mapToDto);
    }

    /**
     * Comprueba el email y la contraseña sin revelar cuál de los dos falló.
     *
     * @param email correo presentado en el formulario
     * @param password contraseña original presentada por el usuario
     * @return datos mínimos del alumno si BCrypt valida la contraseña; vacío si falla
     */
    @Override
    public Optional<AlumnoSesionDatos> autenticar(String email, String password) {
        if (email == null || email.isBlank() || password == null) {
            return Optional.empty();
        }

        return alumnoRepository.findByEmail(email.trim())
                .filter(alumno -> passwordEncoder.matches(password, alumno.getPassword()))
                .map(this::mapToDto);
    }

    /**
     * Convierte la entidad persistente en datos seguros para una sesión.
     *
     * @param alumno entidad encontrada en la base de datos
     * @return DTO sin contraseña ni otros datos personales innecesarios
     */
    private AlumnoSesionDatos mapToDto(Alumno alumno) {
        return new AlumnoSesionDatos(
                alumno.getIdAlumno(),
                alumno.getNombre(),
                alumno.getApellidos(),
                alumno.getEmail(),
                alumno.isTutorialCompletado()
        );
    }
}
