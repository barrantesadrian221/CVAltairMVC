package edu.CVModeloVC.controller;

import edu.CVModeloVC.service.AlumnoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controla el acceso a la página inicial del currículum.
 */
@Controller
public class CvController {

    private final AlumnoService alumnoService;

    public CvController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    /**
     * Muestra el CV del alumno autenticado.
     * @param session sesión HTTP actual
     * @param model datos que se muestran en la vista
     * @return vista del CV o redirección al login si la sesión no es válida
     */
    @GetMapping("/cv")
    public String mostrarCv(HttpSession session, Model model) {
        Object idSesion = session.getAttribute(LoginController.SESSION_ALUMNO_ID);
        if (!(idSesion instanceof Long idAlumno)) {
            return "redirect:/login";
        }

        var alumno = alumnoService.buscarPorId(idAlumno);
        if (alumno.isEmpty()) {
            session.invalidate();
            return "redirect:/login";
        }

        model.addAttribute("alumno", alumno.get());
        return "CV/cv";
    }
}
