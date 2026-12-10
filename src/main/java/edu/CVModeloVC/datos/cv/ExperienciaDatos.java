package edu.CVModeloVC.datos.cv;

/** Datos de experiencia preparados para mostrarse en el CV. */
public record ExperienciaDatos(
        Long idExperiencia,
        String puesto,
        String empresa,
        String periodo,
        String descripcion,
        int posicion
) {
}
