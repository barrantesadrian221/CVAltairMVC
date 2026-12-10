package edu.CVModeloVC.datos.cv;

/** Datos de formación preparados para mostrarse en el CV. */
public record FormacionDatos(
        Long idFormacion,
        String titulo,
        String centro,
        String periodo,
        boolean enCurso,
        int posicion
) {
}
