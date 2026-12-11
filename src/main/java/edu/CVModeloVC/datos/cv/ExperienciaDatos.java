package edu.CVModeloVC.datos.cv;

/**
 * Datos de una experiencia laboral presentados en el CV.
 *
 * @param idExperiencia identificador del registro de experiencia
 * @param puesto cargo desempeñado
 * @param empresa organización empleadora
 * @param periodo intervalo laboral en formato legible
 * @param descripcion resumen de las responsabilidades o logros
 * @param posicion orden de presentación dentro del CV
 */
public record ExperienciaDatos(
        Long idExperiencia,
        String puesto,
        String empresa,
        String periodo,
        String descripcion,
        int posicion
) {
}
