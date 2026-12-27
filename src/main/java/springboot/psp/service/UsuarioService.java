package springboot.psp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springboot.psp.entity.Usuario;
import springboot.psp.repository.UsuarioRepository;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	public Optional<Usuario> findByNombreUsuario(String nombreUsuario) {
		return usuarioRepository.findByNombreUsuario(nombreUsuario);
	}

	// 1.a Registrarse en el sistema (usuario y correo únicos; la contraseña se guarda cifrada con BCrypt;
	//     el rol se fuerza siempre a USUARIO, nunca viene del JSON).
	// 2.b Consultar y editar sus datos personales.
	// 2.c Solicitar la eliminación de su perfil y exportar sus datos personales.
	// 4.a Revisar los usuarios y sus roles (administrador).

}
