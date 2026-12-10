package edu.CVModeloVC.datos.cv;

/** Datos de un idioma preparados para mostrarse en el CV. */
public record IdiomaDatos(
        Long idIdioma,
        String nombre,
        String nivel,
        int posicion
) {
}
