package springboot.psp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.transaction.Transactional;
import springboot.psp.entity.Comentario;
import springboot.psp.entity.Solicitud;
import springboot.psp.entity.TipoEstadoActividad;
import springboot.psp.entity.TipoEstadoSolicitud;
import springboot.psp.entity.Usuario;
import springboot.psp.repository.ComentarioRepository;
import springboot.psp.security.JWTUtils;

@Service
public class ComentarioService {

	@Autowired
	ComentarioRepository comentarioRepository;
	
	@Autowired
	SolicitudService solicitudService;
	
	@Autowired
	JWTUtils jwtUtils;
	
	//3b
	@Transactional
	public int createComentarioValoracion(int idSolicitud, Comentario comentario) {
		Optional<Solicitud> solicitudEncontrada = solicitudService.findById(idSolicitud);
		if (solicitudEncontrada.isEmpty()) {
			return -1;
		}

		Usuario usuario = jwtUtils.userLogin();
		if (solicitudEncontrada.get().getUsuario().getId() != usuario.getId()) {
			return -4;
		}

		if (solicitudEncontrada.get().getTipoSolicitud() != TipoEstadoSolicitud.APROBADA) {
			return -5;
		}

		if (solicitudEncontrada.get().getActividad().getEstadoActividad() != TipoEstadoActividad.FINALIZADA) {
			return -2;
		}

		if (comentario == null || !StringUtils.hasText(comentario.getContenido())
				|| comentario.getValoracion() < 0 || comentario.getValoracion() > 5) {
			return -3;
		}

		comentario.setId(0);
		comentario.setVersion(0);
		comentario.setSolicitud(solicitudEncontrada.get());
		comentarioRepository.save(comentario);
		return 0;
	}
	
	//4d
	public List<Comentario> findAll(){
		return comentarioRepository.findAll();
	}
}
