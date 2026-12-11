package edu.CVModeloVC;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/** Prueba básica de que Spring crea el contexto usando la configuración de test. */
@SpringBootTest
@ActiveProfiles("test")
class CvModeloVcApplicationTests {

	/** Verifica que la aplicación puede iniciar sin conectarse al MySQL de desarrollo. */
	@Test
	void contextLoads() {
	}

}
