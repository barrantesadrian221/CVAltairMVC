package edu.CVModeloVC;

import edu.CVModeloVC.entity.Alumno;
import edu.CVModeloVC.repository.AlumnoRepository;
import edu.CVModeloVC.service.AlumnoService;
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

    private void assertTutorial(String email, boolean completado) {
        Alumno alumno = alumnoRepository.findByEmail(email).orElseThrow();
        assertEquals(completado, alumno.isTutorialCompletado());
    }
}
