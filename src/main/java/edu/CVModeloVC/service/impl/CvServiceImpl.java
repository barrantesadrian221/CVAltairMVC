package edu.CVModeloVC.service.impl;

import edu.CVModeloVC.datos.cv.AlumnoCvDatos;
import edu.CVModeloVC.datos.cv.CVDatos;
import edu.CVModeloVC.datos.cv.CertificacionDatos;
import edu.CVModeloVC.datos.cv.ExperienciaDatos;
import edu.CVModeloVC.datos.cv.FormacionDatos;
import edu.CVModeloVC.datos.cv.HabilidadTecnicaDatos;
import edu.CVModeloVC.datos.cv.IdiomaDatos;
import edu.CVModeloVC.entity.*;
import edu.CVModeloVC.repository.*;
import edu.CVModeloVC.service.CvService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class CvServiceImpl implements CvService {

    private final CvRepository cvRepository;
    private final AlumnoRepository alumnoRepository;
    private final HabilidadTecnicaRepository habilidadTecnicaRepository;
    private final ExperienciaRepository experienciaRepository;
    private final FormacionRepository formacionRepository;
    private final CertificacionRepository certificacionRepository;
    private final IdiomaRepository idiomaRepository;

    public CvServiceImpl(
            CvRepository cvRepository,
            AlumnoRepository alumnoRepository,
            HabilidadTecnicaRepository habilidadTecnicaRepository,
            ExperienciaRepository experienciaRepository,
            FormacionRepository formacionRepository,
            CertificacionRepository certificacionRepository,
            IdiomaRepository idiomaRepository
    ) {
        this.cvRepository = cvRepository;
        this.alumnoRepository = alumnoRepository;
        this.habilidadTecnicaRepository = habilidadTecnicaRepository;
        this.experienciaRepository = experienciaRepository;
        this.formacionRepository = formacionRepository;
        this.certificacionRepository = certificacionRepository;
        this.idiomaRepository = idiomaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CVDatos> obtenerPorAlumno(Long idAlumno) {
        return cvRepository.findByAlumno_IdAlumno(idAlumno)
        .map(this::mapToCVDatos);
    }



    @Override
    @Transactional
    public CVDatos obtenerOCrear(Long idAlumno) {
        return mapToCVDatos(obtenerOCrearCvEntidad(idAlumno));
    }

    @Override
    @Transactional
    public void agregarHabilidad(Long idAlumno, String nombre, String descripcion, boolean destacada) {
        CV cv = obtenerOCrearCvEntidad(idAlumno);
        HabilidadTecnica habilidad = new HabilidadTecnica();
        habilidad.setNombre(nombre);
        habilidad.setDescripcion(descripcion);
        habilidad.setDestacada(destacada);
        habilidad.setAlumno(cv.getAlumno());

        HabilidadTecnica habilidadGuardada = habilidadTecnicaRepository.save(habilidad);

        CvHabilidad relacion = new CvHabilidad();
        relacion.setCv(cv);
        relacion.setHabilidad(habilidadGuardada);
        relacion.setPosicion(cv.getHabilidades().size());
        cv.getHabilidades().add(relacion);
        cvRepository.save(cv);
    }

    @Override
    public void eliminarHabilidad(Long idAlumno, Long idHabilidad) {

    }

    @Override
    @Transactional
    public void agregarExperiencia(Long idAlumno, String puesto, String empresa, String periodo, String descripcion) {
        CV cv = obtenerOCrearCvEntidad(idAlumno);
        Experiencia experiencia = new Experiencia();
        experiencia.setPuesto(puesto);
        experiencia.setEmpresa(empresa);
        experiencia.setPeriodo(periodo);
        experiencia.setDescripcion(descripcion);
        experiencia.setAlumno(cv.getAlumno());

        Experiencia experienciaGuardada = experienciaRepository.save(experiencia);

        CvExperiencia relacion = new CvExperiencia();
        relacion.setCv(cv);
        relacion.setExperiencia(experienciaGuardada);
        relacion.setPosicion(cv.getExperiencias().size());
          cv.getExperiencias().add(relacion);
        cvRepository.save(cv);
    }

    @Override
    @Transactional
    public void eliminarExperiencia(Long idAlumno, Long idExperiencia) {
        CV cv = cvRepository.findByAlumno_IdAlumno(idAlumno)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No existe un CV para el alumno con ID " + idAlumno
                ));

        boolean eliminada = cv.getExperiencias().removeIf(
                relacion -> idExperiencia.equals(relacion.getExperiencia().getIdExperiencia())
        );
        if (!eliminada) {
            throw new EntityNotFoundException(
                    "No existe la experiencia con ID " + idExperiencia + " en el CV del alumno"
            );
        }

        cvRepository.save(cv);
    }

    @Override
    @Transactional
    public void agregarFormacion(Long idAlumno, String titulo, String centro, String periodo, boolean enCurso) {
        CV cv = obtenerOCrearCvEntidad(idAlumno);
        Formacion formacion = new Formacion();
        formacion.setTitulo(titulo);
        formacion.setCentro(centro);
        formacion.setPeriodo(periodo);
        formacion.setEnCurso(enCurso);


        Formacion formacionGuardada = formacionRepository.save(formacion);

        CvFormacion relacion = new CvFormacion();
        relacion.setCv(cv);
        relacion.setFormacion(formacionGuardada);
        relacion.setPosicion(cv.getFormaciones().size());
        cv.getFormaciones().add(relacion);
        cvRepository.save(cv);


    }

    @Override
    @Transactional
    public void eliminarFormacion(Long idAlumno, Long idFormacion) {
        CV cv = cvRepository.findByAlumno_IdAlumno(idAlumno)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No existe un CV para el alumno con ID " + idAlumno
                ));

        boolean eliminada = cv.getFormaciones().removeIf(
                relacion -> idFormacion.equals(relacion.getFormacion().getIdFormacion())
        );
        if (!eliminada) {
            throw new EntityNotFoundException(
                    "No existe la experiencia con ID " + idFormacion + " en el CV del alumno"
            );
        }

        cvRepository.save(cv);
    }


    @Override
    @Transactional
    public void agregarCertificacion(Long idAlumno, String titulo, String emision, LocalDate fechaObtencion) {
        CV cv = obtenerOCrearCvEntidad(idAlumno);
        Certificacion certificacion = new Certificacion();
        certificacion.setTitulo(titulo);
        certificacion.setEmision(emision);
        certificacion.setFechaObtencion(fechaObtencion);
        certificacion.setAlumno(cv.getAlumno());

        Certificacion certificacionGuardada = certificacionRepository.save(certificacion);

        CvCertificacion relacion = new CvCertificacion();
        relacion.setCv(cv);
        relacion.setCertificacion(certificacionGuardada);
        relacion.setPosicion(cv.getCertificaciones().size());
        cv.getCertificaciones().add(relacion);
        cvRepository.save(cv);
    }

    @Override
    @Transactional
    public void eliminarCertificacion(Long idAlumno, Long idCertificacion) {
CV cv =cvRepository.findByAlumno_IdAlumno(idAlumno)
        .orElseThrow(() -> new EntityNotFoundException("No existe un CV para el alumno con id" +idAlumno));

boolean eliminada =cv.getCertificaciones().removeIf(
        relacion -> idCertificacion.equals(relacion.getCertificacion().getIdCertificacion())
);
    }

    @Override
    @Transactional
    public void agregarIdioma(Long idAlumno, String nombre, String nivel) {
        CV cv = obtenerOCrearCvEntidad(idAlumno);
        Idioma idioma = new Idioma();
        idioma.setNombre(nombre);
        idioma.setNivel(nivel);
        idioma.setAlumno(cv.getAlumno());

        Idioma idiomaGuardado = idiomaRepository.save(idioma);

        CvIdioma relacion = new CvIdioma();
        relacion.setCv(cv);
        relacion.setIdioma(idiomaGuardado);
        relacion.setPosicion(cv.getIdiomas().size());
        cv.getIdiomas().add(relacion);
        cvRepository.save(cv);
    }

    @Override
    public void eliminarIdioma(Long idAlumno, Long idIdioma) {

    }


    private CV obtenerOCrearCvEntidad(Long idAlumno) {
        Optional<CV> cvEncontrado = cvRepository.findByAlumno_IdAlumno(idAlumno);
        CV cv;

        if (cvEncontrado.isPresent()) {
            cv = cvEncontrado.get();
        } else {
            Alumno alumno = alumnoRepository.findById(idAlumno)
                    .orElseThrow(() -> new EntityNotFoundException(
                            "No existe el alumno con ID " + idAlumno
                    ));
            CV nuevoCv = new CV();
            nuevoCv.setAlumno(alumno);
            cv = cvRepository.save(nuevoCv);
        }

        return cv;
    }

//METODO AUXILIAR PARA MAPEAR CV A CVDATOS
    private CVDatos mapToCVDatos(CV cv) {
        return new CVDatos(
                cv.getIdCV(),
                new AlumnoCvDatos(
                        cv.getAlumno().getNombre(),
                        cv.getAlumno().getApellidos(),
                        cv.getAlumno().getEmail(),
                        cv.getAlumno().getTelefono()
                ),
                cv.getExperiencias().stream()
                        .map(relacion -> new ExperienciaDatos(
                                relacion.getExperiencia().getIdExperiencia(),
                                relacion.getExperiencia().getPuesto(),
                                relacion.getExperiencia().getEmpresa(),
                                relacion.getExperiencia().getPeriodo(),
                                relacion.getExperiencia().getDescripcion(),
                                relacion.getPosicion()
                        ))
                        .toList(),
                cv.getFormaciones().stream()
                        .map(relacion -> new FormacionDatos(
                                relacion.getFormacion().getIdFormacion(),
                                relacion.getFormacion().getTitulo(),
                                relacion.getFormacion().getCentro(),
                                relacion.getFormacion().getPeriodo(),
                                relacion.getFormacion().isEnCurso(),
                                relacion.getPosicion()
                        ))
                        .toList(),
                cv.getHabilidades().stream()
                        .map(relacion -> new HabilidadTecnicaDatos(
                                relacion.getHabilidad().getIdHabilidadTecnica(),
                                relacion.getHabilidad().getNombre(),
                                relacion.getHabilidad().getDescripcion(),
                                relacion.getHabilidad().isDestacada(),
                                relacion.getPosicion()
                        ))
                        .toList(),
                cv.getIdiomas().stream()
                        .map(relacion -> new IdiomaDatos(
                                relacion.getIdioma().getIdIdioma(),
                                relacion.getIdioma().getNombre(),
                                relacion.getIdioma().getNivel(),
                                relacion.getPosicion()
                        ))
                        .toList(),
                cv.getCertificaciones().stream()
                        .map(relacion -> new CertificacionDatos(
                                relacion.getCertificacion().getIdCertificacion(),
                                relacion.getCertificacion().getTitulo(),
                                relacion.getCertificacion().getEmision(),
                                relacion.getCertificacion().getFechaObtencion(),
                                relacion.getPosicion()
                        ))
                        .toList()
        );
    }
}
