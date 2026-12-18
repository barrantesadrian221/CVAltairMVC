package edu.CVModeloVC;

import edu.CVModeloVC.datos.cv.CVDatos;
import edu.CVModeloVC.datos.cv.ExperienciaDatos;
import edu.CVModeloVC.entity.Alumno;
import edu.CVModeloVC.repository.AlumnoRepository;
import edu.CVModeloVC.service.AlumnoService;
import edu.CVModeloVC.repository.CvRepository;
import edu.CVModeloVC.service.CvService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Comprueba que el perfil demo crea alumnos y permite iniciar sesión con ellos. */
@SpringBootTest
@ActiveProfiles("demo")
class DemoProfileTests {

    @Autowired
    private AlumnoRepository alumnoRepository;

    @Autowired
    private AlumnoService alumnoService;

    @Autowired
    private CvService cvService;

    @Autowired
    private CvRepository cvRepository;

    @Test
    void creaUsuariosDemoEnLaBaseEnMemoria() {
        assertEquals(3, alumnoRepository.count());
        assertTrue(alumnoService.autenticar(
                "ana.demo@example.test",
                "demo123"
        ).isPresent());
        assertTutorial("ana.demo@example.test", false);
        assertTutorial("bruno.demo@example.test", true);
        assertTutorial("carla.demo@example.test", true);
    }

    @Test
    void creaYReutilizaElCvDelAlumno() {
        Alumno ana = alumnoRepository.findByEmail("ana.demo@example.test").orElseThrow();

        CVDatos primerCv = cvService.obtenerOCrear(ana.getIdAlumno());
        CVDatos segundoCv = cvService.obtenerOCrear(ana.getIdAlumno());

        assertEquals(primerCv.idCV(), segundoCv.idCV());
        assertEquals("Ana", primerCv.alumno().nombre());
        assertTrue(cvRepository.findByAlumno_IdAlumno(ana.getIdAlumno()).isPresent());
    }

    @Test
    void guardaHabilidadYLaMuestraEnElCvDelAlumno() {
        Alumno ana = alumnoRepository.findByEmail("ana.demo@example.test").orElseThrow();

        cvService.agregarHabilidad(ana.getIdAlumno(), "Java", "Desarrollo backend", true);

        CVDatos cv = cvService.obtenerPorAlumno(ana.getIdAlumno()).orElseThrow();
        assertEquals(1, cv.habilidades().size());
        assertEquals("Java", cv.habilidades().get(0).nombre());
        assertTrue(cv.habilidades().get(0).destacada());
    }

    @Test
    void guardaExperienciaYLaMuestraEnElCvDelAlumno() {
        Alumno ana = alumnoRepository.findByEmail("ana.demo@example.test").orElseThrow();

        cvService.agregarExperiencia(
                ana.getIdAlumno(),
                "Desarrolladora",
                "Altair",
                "2024-2025",
                "Desarrollo de aplicaciones"
        );

        CVDatos cv = cvService.obtenerPorAlumno(ana.getIdAlumno()).orElseThrow();
        assertEquals(1, cv.experiencias().size());
        assertEquals("Desarrolladora", cv.experiencias().get(0).puesto());
    }

    @Test
    void eliminaExperienciaDelCvDelAlumno() {
        Alumno ana = alumnoRepository.findByEmail("ana.demo@example.test").orElseThrow();
        cvService.agregarExperiencia(
                ana.getIdAlumno(),
                "Puesto para eliminar",
                "Empresa de prueba",
                "2025",
                "Descripción de prueba"
        );
        CVDatos cvAntesDeEliminar = cvService.obtenerPorAlumno(ana.getIdAlumno()).orElseThrow();
        Long idExperiencia = cvAntesDeEliminar.experiencias().stream()
                .filter(experiencia -> experiencia.puesto().equals("Puesto para eliminar"))
                .map(ExperienciaDatos::idExperiencia)
                .findFirst()
                .orElseThrow();

        cvService.eliminarExperiencia(ana.getIdAlumno(), idExperiencia);

        CVDatos cvDespuesDeEliminar = cvService.obtenerPorAlumno(ana.getIdAlumno()).orElseThrow();
        assertFalse(cvDespuesDeEliminar.experiencias().stream()
                .anyMatch(experiencia -> experiencia.idExperiencia().equals(idExperiencia)));
    }

    @Test
    void guardaCertificacionEIdiomaYLosMuestraEnElCvDelAlumno() {
        Alumno ana = alumnoRepository.findByEmail("ana.demo@example.test").orElseThrow();
        LocalDate fechaObtencion = LocalDate.of(2025, 6, 15);

        cvService.agregarCertificacion(
                ana.getIdAlumno(),
                "Java Developer",
                "Oracle",
                fechaObtencion
        );
        cvService.agregarIdioma(ana.getIdAlumno(), "Inglés", "B1/B2");

        CVDatos cv = cvService.obtenerPorAlumno(ana.getIdAlumno()).orElseThrow();
        assertEquals(1, cv.certificaciones().size());
        assertEquals("Java Developer", cv.certificaciones().get(0).titulo());
        assertEquals(fechaObtencion, cv.certificaciones().get(0).fechaObtencion());
        assertEquals(1, cv.idiomas().size());
        assertEquals("Inglés", cv.idiomas().get(0).nombre());
        assertEquals("B1/B2", cv.idiomas().get(0).nivel());
    }

    private void assertTutorial(String email, boolean completado) {
        Alumno alumno = alumnoRepository.findByEmail(email).orElseThrow();
        assertEquals(completado, alumno.isTutorialCompletado());
    }
}
