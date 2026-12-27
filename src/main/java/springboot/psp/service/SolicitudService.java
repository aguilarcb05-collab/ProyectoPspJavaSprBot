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
	

	//3a.a
	public List<Solicitud> findAll(){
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
	
	//3a.b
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

	//NECESARIO PARA EL 3B
	public Optional<Solicitud> findById(int idSolicitud) {
		// TODO Auto-generated method stub
		return solicitudRepository.findById(idSolicitud);
	}
	
	
	
}
