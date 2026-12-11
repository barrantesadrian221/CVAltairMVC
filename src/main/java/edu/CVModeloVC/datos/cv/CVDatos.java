package edu.CVModeloVC.datos.cv;

import java.util.List;

/**
 * Vista de lectura del CV: combina los datos de contacto con las secciones ordenadas.
 *
 * @param idCV identificador del currículum
 * @param alumno datos de contacto públicos del propietario
 * @param experiencias experiencias incluidas en el CV
 * @param formaciones estudios incluidos en el CV
 * @param habilidades habilidades técnicas incluidas en el CV
 * @param idiomas idiomas incluidos en el CV
 * @param certificaciones certificaciones incluidas en el CV
 */
public record CVDatos(
        Long idCV,
        AlumnoCvDatos alumno,
        List<ExperienciaDatos> experiencias,
        List<FormacionDatos> formaciones,
        List<HabilidadTecnicaDatos> habilidades,
        List<IdiomaDatos> idiomas,
        List<CertificacionDatos> certificaciones
) {
}
