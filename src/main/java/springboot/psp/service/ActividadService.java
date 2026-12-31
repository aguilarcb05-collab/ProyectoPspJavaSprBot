package springboot.psp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import springboot.psp.entity.Actividad;
import springboot.psp.entity.TipoEstadoActividad;
import springboot.psp.repository.ActividadRepository;

@Service
public class ActividadService {

	@Autowired
	private ActividadRepository actividadRepository;
	@Autowired
	private SolicitudService solicitudService;

	// 1. b. Consultar las actividades: GET /activities
//  Visitante y usuario: solo las ABIERTA. Administrador: todas.
	public List<Actividad> findDisponibles() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth != null) {
			for (GrantedAuthority a : auth.getAuthorities()) {
				if (a.getAuthority().equals("ADMINISTRADOR")) {
					return actividadRepository.findAll();
				}
			}
		}
		return actividadRepository.findByEstadoActividad(TipoEstadoActividad.ABIERTA);
	}

	// 1. b. Consultar la información de una actividad: GET /activities/{id}
	public Optional<Actividad> findById(int id) {
		return actividadRepository.findById(id);
	}

	// 4. b. Crear una actividad: POST /activities

	public Actividad create(Actividad datos) {
		// RNF: la hora de fin es posterior a la de inicio y el máximo de participantes
		// es mayor que 0
		if (datos.getHoraInicio() == null || datos.getHoraFinalizacion() == null
				|| !datos.getHoraFinalizacion().isAfter(datos.getHoraInicio())
				|| datos.getMaximosParticipantes() <= 0) {
			return null;
		}
		Actividad nueva = new Actividad();
		nueva.setNombre(datos.getNombre());
		nueva.setDescripcion(datos.getDescripcion());
		nueva.setFecha(datos.getFecha());
		nueva.setHoraInicio(datos.getHoraInicio());
		nueva.setHoraFinalizacion(datos.getHoraFinalizacion());
		nueva.setUbicacion(datos.getUbicacion());
		nueva.setMaximosParticipantes(datos.getMaximosParticipantes());
		nueva.setEstadoActividad(datos.getEstadoActividad());
		return actividadRepository.save(nueva);
	}

	// 4. b. Modificar una actividad: PUT /activities/{id}
	@Transactional
	public boolean update(int id, Actividad datos) {
		if (datos.getHoraInicio() == null || datos.getHoraFinalizacion() == null
				|| !datos.getHoraFinalizacion().isAfter(datos.getHoraInicio())
				|| datos.getMaximosParticipantes() <= 0) {
			return false;
		}
		Actividad actividad = actividadRepository.findById(id).get();
		actividad.setNombre(datos.getNombre());
		actividad.setDescripcion(datos.getDescripcion());
		actividad.setFecha(datos.getFecha());
		actividad.setHoraInicio(datos.getHoraInicio());
		actividad.setHoraFinalizacion(datos.getHoraFinalizacion());
		actividad.setUbicacion(datos.getUbicacion());
		actividad.setMaximosParticipantes(datos.getMaximosParticipantes());
		actividad.setEstadoActividad(datos.getEstadoActividad());
		return true; // sin save: la actividad es gestionada
	}

	// 4. b. Eliminar una actividad: DELETE /activities/{id}
	@Transactional
	public boolean delete(int id) {
		Optional<Actividad> actividadO = actividadRepository.findById(id);
		if (actividadO.isEmpty()) {
			return false;
		}
		solicitudService.deleteByActividad(actividadO.get());
		actividadRepository.delete(actividadO.get());
		return true;
	}
}
