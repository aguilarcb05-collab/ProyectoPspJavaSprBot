package springboot.psp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import springboot.psp.entity.Actividad;
import springboot.psp.entity.Solicitud;
import springboot.psp.entity.Usuario;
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
	
	
}
