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
