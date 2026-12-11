package edu.CVModeloVC.datos.cv;

import java.time.LocalDate;

/**
 * Datos de una certificación presentados en el CV.
 *
 * @param idCertificacion identificador de la certificación
 * @param titulo nombre de la credencial
 * @param emision entidad que la emitió
 * @param fechaObtencion fecha en que se obtuvo
 * @param posicion orden de presentación dentro del CV
 */
public record CertificacionDatos(
        Long idCertificacion,
        String titulo,
        String emision,
        LocalDate fechaObtencion,
        int posicion
) {
}
