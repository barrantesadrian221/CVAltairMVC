package edu.CVModeloVC;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Punto de entrada de Spring Boot y raíz del escaneo de componentes. */
@SpringBootApplication
public class CvModeloVcApplication {

	/**
	 * Arranca el contexto de Spring y el servidor web integrado.
	 *
	 * @param args argumentos opcionales recibidos al iniciar la aplicación
	 */
	public static void main(String[] args) {
		SpringApplication.run(CvModeloVcApplication.class, args);
	}

}
