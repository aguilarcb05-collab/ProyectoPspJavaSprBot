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
	
	

	// 1.b Consultar las actividades disponibles y su información (público).
	// 4.b Crear, consultar, modificar y eliminar actividades (administrador).
	//     Al eliminar una actividad, borrar antes sus solicitudes (no hay cascade).
	// RNF: estado ABIERTA / CERRADA / FINALIZADA; no se admiten solicitudes con el plazo cerrado.

}
