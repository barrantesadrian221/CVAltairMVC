package edu.CVModeloVC.datos.cv;

/**
 * Datos de un idioma presentados en el CV.
 *
 * @param idIdioma identificador del registro
 * @param nombre nombre del idioma
 * @param nivel nivel de dominio declarado
 * @param posicion orden de presentación dentro del CV
 */
public record IdiomaDatos(
        Long idIdioma,
        String nombre,
        String nivel,
        int posicion
) {
}
