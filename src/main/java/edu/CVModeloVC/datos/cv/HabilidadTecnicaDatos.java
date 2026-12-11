package edu.CVModeloVC.datos.cv;

/**
 * Datos de una habilidad técnica presentados en el CV.
 *
 * @param idHabilidadTecnica identificador del registro
 * @param nombre nombre de la habilidad
 * @param descripcion detalle opcional del conocimiento
 * @param destacada indica si debe resaltarse en la presentación
 * @param posicion orden de presentación dentro del CV
 */
public record HabilidadTecnicaDatos(
        Long idHabilidadTecnica,
        String nombre,
        String descripcion,
        boolean destacada,
        int posicion
) {
}
