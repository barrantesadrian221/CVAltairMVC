package edu.CVModeloVC.controller;

import edu.CVModeloVC.datos.perfil.AlumnoSesionDatos;
import edu.CVModeloVC.service.AlumnoService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

/**
 * Atiende las vistas y el envío del formulario de inicio de sesión.
 */
@Controller
public class LoginController {

    /** Nombre del atributo de sesión que identifica al alumno autenticado. */
    public static final String SESSION_ALUMNO_ID = "idAlumno";

    private final AlumnoService alumnoService;

    /**
     * Crea el controlador con el servicio que consulta y autentica alumnos.
     * @param alumnoService servicio de autenticación de alumnos existentes
     */
    public LoginController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    /**
     * Muestra el formulario de inicio de sesión.
     *
     * @return nombre de la plantilla Thymeleaf del login
     */
    @GetMapping("/login")
    public String mostrarFormularioLogin() {
        return "Login/login";
    }

    /**
     * Valida las credenciales y abre una sesión si pertenecen a un alumno.
     *
     * @param email correo introducido en el formulario
     * @param password contraseña introducida, comparada con el hash almacenado
     * @param request petición HTTP usada para crear y renovar el identificador de sesión
     * @param model modelo para mostrar un error genérico si falla la autenticación
     * @return vista de login si falla o redirección al CV si tiene éxito
     */
    @PostMapping("/login")
    public String iniciarSesion(
            @RequestParam String email,
            @RequestParam String password,
            HttpServletRequest request,
            Model model
    ) {
        Optional<AlumnoSesionDatos> alumno = alumnoService.autenticar(email, password);

        if (alumno.isEmpty()) {
            model.addAttribute("error", "Email o contraseña incorrectos.");
            return "Login/login";
        }

        HttpSession session = request.getSession();
        request.changeSessionId();
        session.setAttribute(SESSION_ALUMNO_ID, alumno.get().idAlumno());

        return "redirect:/cv";
    }
}
