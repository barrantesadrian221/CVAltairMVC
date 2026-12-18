package edu.CVModeloVC.controller;

import edu.CVModeloVC.service.AlumnoService;
import edu.CVModeloVC.service.CvService;
import jakarta.servlet.http.HttpSession;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

/**
 * Controla el acceso a la página inicial del currículum.
 */
@Controller
public class CvController {

    private final AlumnoService alumnoService;
    private final CvService cvService;

    public CvController(AlumnoService alumnoService, CvService cvService) {
        this.alumnoService = alumnoService;
        this.cvService = cvService;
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
        model.addAttribute("cv", cvService.obtenerOCrear(idAlumno));
        return "CV/cv";
    }

    @GetMapping("/cv/edicion")
    public String mostrarEdicionCv(HttpSession session, Model model) {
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
        model.addAttribute("cv", cvService.obtenerOCrear(idAlumno));
        return "CV/cvEdicion";
    }


    @PostMapping("/cv/habilidades")
    public String guardarHabilidades(
        @RequestParam("habilidad-nombre") String nombre,
        @RequestParam("habilidad-descripcion") String descripcion,
        @RequestParam(value = "habilidad-destacada", defaultValue = "false") boolean destacada,
        HttpSession session
    ) {
        Object idSesion = session.getAttribute(LoginController.SESSION_ALUMNO_ID);
        if (!(idSesion instanceof Long idAlumno)) {
            return "redirect:/login";
        }

        cvService.agregarHabilidad(idAlumno, nombre, descripcion, destacada);
        return "redirect:/cv";
    }



    @PostMapping("/cv/experiencia")
    public  String guardarExperiencia(
        @RequestParam("experiencia-puesto") String puesto,
        @RequestParam("experiencia-empresa") String empresa,
        @RequestParam("experiencia-periodo") String periodo,
        @RequestParam("experiencia-descripcion")String descripcion,
           HttpSession session
    ) {
        Object idSesion = session.getAttribute(LoginController.SESSION_ALUMNO_ID);
        if (!(idSesion instanceof Long idAlumno)) {
            return "redirect:/login";
        }

        cvService.agregarExperiencia(idAlumno, puesto, empresa, periodo, descripcion);
        return "redirect:/cv";
    }

    @PostMapping("/cv/experiencia/{idExperiencia}/eliminar")
    public String eliminarExperiencia(
            @PathVariable Long idExperiencia,
            HttpSession session
    ) {
        Object idSesion = session.getAttribute(LoginController.SESSION_ALUMNO_ID);
        if (!(idSesion instanceof Long idAlumno)) {
            return "redirect:/login";
        }

        cvService.eliminarExperiencia(idAlumno, idExperiencia);
        return "redirect:/cv/edicion";
    }

    @PostMapping("/cv/formacion")
    public String guardarFormacion(
            @RequestParam("formacion-titulo") String titulo,
            @RequestParam("formacion-centro") String centro,
            @RequestParam("formacion-periodo") String periodo,
            @RequestParam(value = "formacion-enCurso", defaultValue = "false") boolean enCurso,
            HttpSession session
    ){
        Object idSesion = session.getAttribute(LoginController.SESSION_ALUMNO_ID);
        if(!(idSesion instanceof Long idAlumno)){
            return "redirect:/login";
        }
        cvService.agregarFormacion(idAlumno, titulo, centro, periodo, enCurso);
        return "redirect:/cv";
    }

    @PostMapping("/cv/formacion/{idFormacion}/eliminar")
    public String eliminarFormacion(
            @PathVariable Long idFormacion,
            HttpSession session
    ) {
        Object idSesion = session.getAttribute(LoginController.SESSION_ALUMNO_ID);
        if (!(idSesion instanceof Long idAlumno)) {
            return "redirect:/login";
        }

        cvService.eliminarFormacion(idAlumno, idFormacion);
        return "redirect:/cv/edicion";
    }

    @PostMapping("/cv/certificaciones")
    public String guardarCertificacion(
            @RequestParam("certificacion-titulo") String titulo,
            @RequestParam("certificacion-emision") String emision,
            @RequestParam("certificacion-fecha")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaObtencion,
            HttpSession session
    ) {
        Object idSesion = session.getAttribute(LoginController.SESSION_ALUMNO_ID);
        if (!(idSesion instanceof Long idAlumno)) {
            return "redirect:/login";
        }

        cvService.agregarCertificacion(idAlumno, titulo, emision, fechaObtencion);
        return "redirect:/cv";
    }

    @PostMapping("/cv/certificacion/{idCertificacion}/eliminar")
    public String eliminarCertificacion(
            @PathVariable Long idCertificacion,
            HttpSession session
    )
{
        Object idSesion = session.getAttribute(LoginController.SESSION_ALUMNO_ID);
        if (!(idSesion instanceof Long idAlumno)) {
            return "redirect:/login";
        }

        cvService.eliminarCertificacion(idAlumno, idCertificacion);
        return "redirect:/cv/edicion";
    }

    @PostMapping("/cv/idiomas")
    public String guardarIdioma(
            @RequestParam("idioma-nombre") String nombre,
            @RequestParam("idioma-nivel") String nivel,
            HttpSession session
    ) {
        Object idSesion = session.getAttribute(LoginController.SESSION_ALUMNO_ID);
        if (!(idSesion instanceof Long idAlumno)) {
            return "redirect:/login";
        }

        cvService.agregarIdioma(idAlumno, nombre, nivel);
        return "redirect:/cv";
    }



}
