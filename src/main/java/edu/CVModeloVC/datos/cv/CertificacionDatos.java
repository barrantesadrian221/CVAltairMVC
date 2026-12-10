package edu.CVModeloVC.datos.cv;

import java.time.LocalDate;

/** Datos de una certificación preparados para mostrarse en el CV. */
public record CertificacionDatos(
        Long idCertificacion,
        String titulo,
        String emision,
        LocalDate fechaObtencion,
        int posicion
) {
}
