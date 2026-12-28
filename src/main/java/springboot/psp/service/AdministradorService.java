package springboot.psp.service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import springboot.psp.entity.Administrador;
import springboot.psp.entity.Rol;
import springboot.psp.repository.AdministradorRepository;

@Service
public class AdministradorService {

	@Autowired
	private AdministradorRepository administradorRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public Optional<Administrador> findByNombreUsuario(String nombreUsuario) {
		return administradorRepository.findByNombreUsuario(nombreUsuario);
	}

	// Primer administrador, solo si todavía no existe. La contraseña se guarda cifrada.
	@Transactional
	public void crearAdministradorInicial() {
		if (administradorRepository.findByNombreUsuario("admin").isEmpty()) {
			Administrador admin = new Administrador();
			admin.setNombreUsuario("admin");
			admin.setNombre("Admin");
			admin.setApellidos("ActivaPlus");
			admin.setFechaNacimiento(LocalDate.of(1990, 1, 1));
			admin.setCorreo("admin@activaplus.com");
			admin.setContrasena(passwordEncoder.encode("admin"));
			admin.setRol(Rol.ADMINISTRADOR);
			administradorRepository.save(admin);
		}
	}
}
