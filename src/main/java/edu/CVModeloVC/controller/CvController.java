package edu.CVModeloVC.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controla el acceso a la página inicial del currículum.
 */
@Controller
public class CvController {

    /**
     * Muestra la página de bienvenida solo cuando existe un alumno en la sesión.
     * @param session sesión HTTP actual
     * @return vista del CV o redirección al login si no hay sesión de alumno
     */
    @GetMapping("/cv")
    public String mostrarCv(HttpSession session) {
        if (session.getAttribute(LoginController.SESSION_ALUMNO_ID) == null) {
            return "redirect:/login";
        }

        return "CV/cv";
    }
}
