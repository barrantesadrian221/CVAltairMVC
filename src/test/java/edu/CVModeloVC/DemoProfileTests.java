package edu.CVModeloVC;

import edu.CVModeloVC.repository.AlumnoRepository;
import edu.CVModeloVC.service.AlumnoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Comprueba que el perfil demo crea sus cuentas en H2 y permite autenticar una.
 */
@SpringBootTest
@ActiveProfiles("demo")
class DemoProfileTests {

    @Autowired
    private AlumnoRepository alumnoRepository;

    @Autowired
    private AlumnoService alumnoService;

    /** Verifica el número de cuentas temporales creadas al iniciar el perfil demo. */
    @Test
    void creaUsuariosDemoEnLaBaseEnMemoria() {
        assertEquals(3, alumnoRepository.count());
        assertTrue(alumnoService.autenticar(
                "ana.demo@example.test",
                "demo123"
        ).isPresent());
    }
}
