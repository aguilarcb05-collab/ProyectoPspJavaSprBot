package springboot.psp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springboot.psp.repository.ActividadRepository;
import springboot.psp.repository.AdministradorRepository;
import springboot.psp.repository.SolicitudRepository;
import springboot.psp.repository.UsuarioRepository;

@Service
public class ActividadService {
	
	@Autowired
	ActividadRepository actividadRepository;
	@Autowired
	AdministradorRepository administradorRepository;
	@Autowired
	UsuarioRepository usuarioRepository;
	@Autowired
	SolicitudRepository solicitudRepository;
	
	

	// 1. b. Consultar las actividades disponibles y su información.
	// 4. b. Administrar las actividades, pudiendo crearlas, consultarlas, modificarlas y eliminarlas.
	//       Al eliminar una actividad hay que borrar antes sus solicitudes (no hay cascade).
	// RNF: estado ABIERTA / CERRADA / FINALIZADA; la hora de fin es posterior a la de inicio;
	//      el máximo de participantes es mayor que 0.

}
