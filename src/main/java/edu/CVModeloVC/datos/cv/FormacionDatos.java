package edu.CVModeloVC.datos.cv;

/**
 * Datos de un estudio o formación presentados en el CV.
 *
 * @param idFormacion identificador del registro
 * @param titulo nombre del título o programa
 * @param centro institución educativa
 * @param periodo intervalo de estudio en formato legible
 * @param enCurso indica si la formación todavía continúa
 * @param posicion orden de presentación dentro del CV
 */
public record FormacionDatos(
        Long idFormacion,
        String titulo,
        String centro,
        String periodo,
        boolean enCurso,
        int posicion
) {
}
