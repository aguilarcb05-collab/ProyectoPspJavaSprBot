package springboot.psp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import springboot.psp.entity.Rol;
import springboot.psp.entity.Usuario;
import springboot.psp.repository.ActorRepository;
import springboot.psp.repository.UsuarioRepository;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private ActorRepository actorRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public Optional<Usuario> findByNombreUsuario(String nombreUsuario) {
		return usuarioRepository.findByNombreUsuario(nombreUsuario);
	}

	// 1.a Registrarse en el sistema. El rol se fuerza a USUARIO y la contraseña se guarda cifrada.
	@Transactional
	public Usuario create(Usuario usuario) {
		if (actorRepository.findByNombreUsuario(usuario.getNombreUsuario()).isPresent()
				|| actorRepository.findByCorreo(usuario.getCorreo()).isPresent()) {
			return null;
		}
		usuario.setId(0);
		usuario.setVersion(0);
		usuario.setRol(Rol.USUARIO);
		usuario.setContrasena(passwordEncoder.encode(usuario.getContrasena()));
		return usuarioRepository.save(usuario);
	}
}
