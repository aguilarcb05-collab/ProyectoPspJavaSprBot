package springboot.psp.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import springboot.psp.entity.Actividad;
import springboot.psp.entity.Solicitud;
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
	
	@Autowired
	JWTUtils jwtUtils;
	

	//3a.b
	public List<Solicitud> findAllMe(){
		List<Solicitud> todasSolicitudes=solicitudRepository.findAll();
		List<Solicitud> misSolicitudes=new ArrayList<Solicitud>();
		Usuario usuario=jwtUtils.userLogin();
		
		for(Solicitud s: todasSolicitudes) {
			if(usuario.getSolicitudes().contains(s)) {
				misSolicitudes.add(s);
			}
		}
		
		return misSolicitudes;
	}
	
	//3a.c
	public int deleteBySolicitudPendiente(int id) {
		Optional<Solicitud> solicitudEncontrada=solicitudRepository.findById(id);
		if(solicitudEncontrada.isEmpty()) {
			return -1;
			
		}
		
		if(solicitudEncontrada.get().getTipoSolicitud()==TipoEstadoSolicitud.PENDIENTE) {
			solicitudRepository.deleteById(id);
			return 0;
		} else {
			return -2;
		}
		
	}
	// 3. a. Solicitar su inscripción en actividades, consultar el estado de sus solicitudes y
	//       cancelar aquellas que se encuentren en estado "PENDIENTE".
	//       RNF: una sola solicitud por usuario y actividad; no superar el máximo de participantes;
	//            no solicitar con el plazo cerrado; la solicitud nace en estado PENDIENTE.
	// 3. b. Añadir una valoración sobre una actividad en la que haya participado una vez que
	//       esta haya finalizado: solo la suya, solicitud APROBADA y actividad FINALIZADA.
	// 4. c. Consultar las solicitudes de inscripción, pudiendo consultarlas, aprobarlas y rechazarlas.
	//       RNF: no aprobar si se ha alcanzado el número máximo de participantes.
	// 4. d. Revisar los comentarios realizados por los participantes de las actividades.

	//NECESARIO PARA EL 3B y 4c.b
	public Optional<Solicitud> findById(int idSolicitud) {
		// TODO Auto-generated method stub
		return solicitudRepository.findById(idSolicitud);
	}
	
	//4c.a
	public List<Solicitud> findAll(){
		return solicitudRepository.findAll();
	}
	
	//4c.c
	public int aprove(int idSolicitud) {
		Optional<Solicitud> solicitudEncontrada=solicitudRepository.findById(idSolicitud);
		if(solicitudEncontrada.isEmpty()) {
			return -1;
		}
		
		if(solicitudEncontrada.get().getTipoSolicitud()==TipoEstadoSolicitud.PENDIENTE) {
			solicitudEncontrada.get().setTipoSolicitud(TipoEstadoSolicitud.APROBADA);
			return 0;
		}else {
			return -2;
		}
		
	}
	
	//4c.d
	public int disaprove(int idSolicitud) {
		Optional<Solicitud> solicitudEncontrada=solicitudRepository.findById(idSolicitud);
		if(solicitudEncontrada.isEmpty()) {
			return -1;
		}
		
		if(solicitudEncontrada.get().getTipoSolicitud()==TipoEstadoSolicitud.PENDIENTE) {
			solicitudEncontrada.get().setTipoSolicitud(TipoEstadoSolicitud.RECHAZADA);
			return 0;
		}else {
			return -2;
		}
	}
	
	
}
