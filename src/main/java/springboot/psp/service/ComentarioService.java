package springboot.psp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import springboot.psp.entity.Comentario;
import springboot.psp.entity.Solicitud;
import springboot.psp.entity.TipoEstadoActividad;
import springboot.psp.repository.ComentarioRepository;

@Service
public class ComentarioService {

	@Autowired
	ComentarioRepository comentarioRepository;
	
	@Autowired
	SolicitudService solicitudService;
	
	//3b
	@Transactional
	public int createComentarioValoracion(int idSolicitud, Comentario comentario) {
		Optional<Solicitud> solicitudEncontrada=solicitudService.findById(idSolicitud);
		if(solicitudEncontrada.isEmpty()) {
			return -1;
		}
		
		if(solicitudEncontrada.get().getActividad().getEstadoActividad()!=TipoEstadoActividad.FINALIZADA) {
			return -2;
		}
		
		if(comentario.getValoracion()<0||comentario.getValoracion()>5) {
			return -3;
		}
		
		
		comentarioRepository.save(comentario);
		return 0;
	}
}
