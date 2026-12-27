package springboot.psp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import jakarta.transaction.Transactional;
import springboot.psp.entity.Actor;
import springboot.psp.entity.Usuario;
import springboot.psp.repository.ActorRepository;
import springboot.psp.repository.SolicitudRepository;
import springboot.psp.security.JWTUtils;

@Service
public class ActorService implements UserDetailsService {

	@Autowired
	private ActorRepository actorRepository;

	@Autowired
	private SolicitudRepository solicitudRepository;

	@Autowired
	@Lazy
	private PasswordEncoder passwordEncoder;

	@Autowired
	@Lazy
	private JWTUtils JWTUtils;

	public Optional<Actor> findByNombreUsuario(String nombreUsuario) {
		return actorRepository.findByNombreUsuario(nombreUsuario);
	}

	@Override
	public UserDetails loadUserByUsername(String nombreUsuario) throws UsernameNotFoundException {
		Optional<Actor> actorO = actorRepository.findByNombreUsuario(nombreUsuario);
		if (actorO.isEmpty()) {
			throw new UsernameNotFoundException("Usuario no encontrado: " + nombreUsuario);
		}
		Actor actor = actorO.get();
		List<GrantedAuthority> authorities = new ArrayList<>();
		authorities.add(new SimpleGrantedAuthority(actor.getRol().toString()));
		return new User(actor.getNombreUsuario(), actor.getContrasena(), authorities);
	}

	// 2.b y 2.c: el actor autenticado, usuario o administrador, sale del token.
	@Transactional
	public Actor getActorLogueado() {
		Object login = JWTUtils.userLogin();
		if (login instanceof Actor) {
			return (Actor) login;
		}
		return null;
	}

	@Transactional
	public List<Actor> findAll() {
		return actorRepository.findAll();
	}

	public boolean datosPersonalesValidos(Actor actor) {
		return actor != null && StringUtils.hasText(actor.getNombreUsuario()) && StringUtils.hasText(actor.getNombre())
				&& StringUtils.hasText(actor.getApellidos()) && actor.getFechaNacimiento() != null
				&& StringUtils.hasText(actor.getCorreo()) && actor.getCorreo().contains("@");
	}

	// 2.b Editar sus datos personales. El id y el rol no se cambian desde el JSON.
	@Transactional
	public Actor update(Actor datos) {
		Actor actorLogin = getActorLogueado();
		if (actorLogin == null || !datosPersonalesValidos(datos)) {
			return null;
		}

		Optional<Actor> porNombre = actorRepository.findByNombreUsuario(datos.getNombreUsuario());
		if (porNombre.isPresent() && porNombre.get().getId() != actorLogin.getId()) {
			return null;
		}

		Optional<Actor> porCorreo = actorRepository.findByCorreo(datos.getCorreo());
		if (porCorreo.isPresent() && porCorreo.get().getId() != actorLogin.getId()) {
			return null;
		}

		actorLogin.setNombreUsuario(datos.getNombreUsuario());
		actorLogin.setNombre(datos.getNombre());
		actorLogin.setApellidos(datos.getApellidos());
		actorLogin.setFechaNacimiento(datos.getFechaNacimiento());
		actorLogin.setFotografia(datos.getFotografia());
		actorLogin.setCorreo(datos.getCorreo());
		if (StringUtils.hasText(datos.getContrasena())) {
			actorLogin.setContrasena(passwordEncoder.encode(datos.getContrasena()));
		}
		return actorRepository.save(actorLogin);
	}

	// 2.c Exportar sus datos personales.
	@Transactional
	public Actor exportarDatos() {
		return getActorLogueado();
	}

	// 2.c Solicitar la eliminación de su perfil.
	@Transactional
	public boolean delete() {
		Actor actorLogin = getActorLogueado();
		if (actorLogin == null) {
			return false;
		}
		if (actorLogin instanceof Usuario) {
			solicitudRepository.deleteByUsuarioId(actorLogin.getId());
		}
		actorRepository.delete(actorLogin);
		return true;
	}
}
