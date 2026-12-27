package springboot.psp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springboot.psp.entity.Administrador;
import springboot.psp.repository.AdministradorRepository;

@Service
public class AdministradorService {

	@Autowired
	private AdministradorRepository administradorRepository;

	public Optional<Administrador> findByNombreUsuario(String nombreUsuario) {
		return administradorRepository.findByNombreUsuario(nombreUsuario);
	}

	// 4.a Revisar los usuarios y sus roles.
	// 4.c Consultar, aprobar y rechazar solicitudes (no aprobar si se alcanzó el máximo de participantes).
	// 4.d Revisar los comentarios (el comentario es un atributo de Solicitud: ver SolicitudService).

}
