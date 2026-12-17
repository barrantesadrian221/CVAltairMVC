package edu.CVModeloVC;

import edu.CVModeloVC.datos.cv.CVDatos;
import edu.CVModeloVC.entity.Alumno;
import edu.CVModeloVC.repository.AlumnoRepository;
import edu.CVModeloVC.service.AlumnoService;
import edu.CVModeloVC.repository.CvRepository;
import edu.CVModeloVC.service.CvService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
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

    private void assertTutorial(String email, boolean completado) {
        Alumno alumno = alumnoRepository.findByEmail(email).orElseThrow();
        assertEquals(completado, alumno.isTutorialCompletado());
    }
}
