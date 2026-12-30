package springboot.psp.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import springboot.psp.entity.Actividad;
import springboot.psp.entity.Solicitud;
import springboot.psp.entity.TipoEstadoActividad;
import springboot.psp.entity.TipoEstadoSolicitud;
import springboot.psp.entity.Usuario;
import springboot.psp.repository.ActividadRepository;
import springboot.psp.repository.SolicitudRepository;
import springboot.psp.repository.UsuarioRepository;
import springboot.psp.security.JWTUtils;

@Service
public class SolicitudService {

	@Autowired
	SolicitudRepository solicitudRepository;
	@Autowired
	ActividadRepository actividadRepository;
	@Autowired
	UsuarioRepository usuarioRepository;

	// @Lazy: ActividadService tambien usa SolicitudService (borrar solicitudes) y Spring no admite el ciclo
	@Autowired
	@Lazy
	private ActividadService actividadService;

	@Autowired
	JWTUtils jwtUtils;

	// ===== Carlos =====

	//3a.b
	@Transactional
	public List<Solicitud> findAllMe(){
		Usuario usuario = jwtUtils.userLogin();
		return solicitudRepository.findByUsuario(usuario);
	}

	
	//3a.c
@Transactional
	public int deleteBySolicitudPendiente(int id) {
		Optional<Solicitud> solicitudEncontrada=solicitudRepository.findById(id);
		if(solicitudEncontrada.isEmpty()) {
			return -1;
		}
		Usuario usuario = jwtUtils.userLogin();
		if (solicitudEncontrada.get().getUsuario().getId() != usuario.getId()) {
			return -3;
		}
		if (solicitudEncontrada.get().getTipoSolicitud() != TipoEstadoSolicitud.PENDIENTE) {
			return -2;
		}
		solicitudRepository.deleteById(id);
		return 0;

	}

	//NECESARIO PARA EL 3B y 4c.b
	public Optional<Solicitud> findById(int idSolicitud) {
		return solicitudRepository.findById(idSolicitud);
	}

	
	//4c.a
	public List<Solicitud> findAll(){
		return solicitudRepository.findAll();
	}
	
	//4c.c
	@Transactional
	public int aprove(int idSolicitud) {
		Optional<Solicitud> solicitudEncontrada = solicitudRepository.findById(idSolicitud);
		if (solicitudEncontrada.isEmpty()) {
			return -1;
		}
		if (solicitudEncontrada.get().getTipoSolicitud() != TipoEstadoSolicitud.PENDIENTE) {
			return -2;
		}
		Actividad actividad = solicitudEncontrada.get().getActividad();
		long aprobadas = solicitudRepository.countByActividadAndTipoSolicitud(actividad,
				TipoEstadoSolicitud.APROBADA);
		if (aprobadas >= actividad.getMaximosParticipantes()) {
			return -3;
		}
		solicitudEncontrada.get().setTipoSolicitud(TipoEstadoSolicitud.APROBADA);
		return 0;
		
	}
	
	//4c.d
	@Transactional
	public int disaprove(int idSolicitud) {
		Optional<Solicitud> solicitudEncontrada=solicitudRepository.findById(idSolicitud);
		if(solicitudEncontrada.isEmpty()) {
			return -1;
		}
		
		if (solicitudEncontrada.get().getTipoSolicitud() != TipoEstadoSolicitud.PENDIENTE) {
			return -2;
		}
		solicitudEncontrada.get().setTipoSolicitud(TipoEstadoSolicitud.RECHAZADA);
		return 0;
	}
	
	

	// ===== Jaime =====

	// 3.a Solicitar su inscripción en una actividad: POST /activities/{id}/solicitudes
	//  1 = creada (201), -1 = no existe (404), -2 = no está ABIERTA (409),
	// -3 = ya tiene solicitud (409), -4 = actividad llena (409)
	@Transactional
	public int solicitar(int idActividad) {
		Optional<Actividad> actividadO = actividadService.findById(idActividad);
		if (actividadO.isEmpty()) {
			return -1;
		}
		Actividad actividad = actividadO.get();
		if (actividad.getEstadoActividad() != TipoEstadoActividad.ABIERTA) {
			return -2;
		}
		Usuario usuario = jwtUtils.userLogin();
		if (solicitudRepository.existsByUsuarioAndActividad(usuario, actividad)) {
			return -3;
		}
		long aprobadas = solicitudRepository.countByActividadAndTipoSolicitud(actividad,
				TipoEstadoSolicitud.APROBADA);
		if (aprobadas >= actividad.getMaximosParticipantes()) {
			return -4;
		}
		Solicitud solicitud = new Solicitud();
		solicitud.setUsuario(usuario);
		solicitud.setActividad(actividad);
		solicitud.setFechaSolicitud(LocalDate.now());
		solicitud.setTipoSolicitud(TipoEstadoSolicitud.PENDIENTE);
		solicitudRepository.save(solicitud);
		return 1;
	}

	// lo usa ActividadService.delete: no hay cascade, se borran antes las solicitudes
	@Transactional
	public void deleteByActividad(Actividad actividad) {
		solicitudRepository.deleteByActividad(actividad);
	}

	// 3. b. Añadir una valoración sobre una actividad en la que haya participado una vez que
	//       esta haya finalizado: solo la suya, solicitud APROBADA y actividad FINALIZADA.
	// 4. c. Consultar las solicitudes de inscripción, pudiendo consultarlas, aprobarlas y rechazarlas.
	//       RNF: no aprobar si se ha alcanzado el número máximo de participantes.
	// 4. d. Revisar los comentarios realizados por los participantes de las actividades.
}
