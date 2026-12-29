package springboot.psp.security;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import jakarta.servlet.http.HttpServletRequest;
import springboot.psp.entity.Actor;
import springboot.psp.service.ActorService;
import springboot.psp.service.AdministradorService;
import springboot.psp.service.UsuarioService;

@Component
public class JWTUtils {
	@Autowired
	private ActorService actorService;

	// @Lazy evita el ciclo cuando UsuarioService use el PasswordEncoder
	@Autowired
	@Lazy
	private UsuarioService usuarioService;

	@Autowired
	@Lazy
	private AdministradorService administradorService;

	private static final String JWT_FIRMA = "activaplus";
	// En milisegundos: 1 dia
	private static final long EXTENCION_TOKEN = 86400 * 1000L;

	public String getToken(HttpServletRequest request) {
		String tokenBearer = request.getHeader("Authorization");
		if (StringUtils.hasText(tokenBearer) && tokenBearer.startsWith("Bearer ")) {
			return tokenBearer.substring(7);
		}
		return null;
	}

	public boolean validateToken(String token) {
		try {
			Jwts.parser().setSigningKey(JWT_FIRMA).parseClaimsJws(token);
			return true;
		} catch (Exception e) {
			throw new AuthenticationCredentialsNotFoundException("JWT ha experido o no es valido");
		}
	}

	public String generateToken(Authentication authentication) {
		String username = authentication.getName();
		Date fechaActual = new Date();
		Date fechaExpiracion = new Date(fechaActual.getTime() + EXTENCION_TOKEN);
		String rol = authentication.getAuthorities().iterator().next().getAuthority();
		String token = Jwts.builder().setSubject(username).setIssuedAt(fechaActual).setExpiration(fechaExpiracion)
				.claim("rol", rol).signWith(SignatureAlgorithm.HS512, JWT_FIRMA).compact();
		return token;
	}

	public String getUsernameOfToken(String token) {
		return Jwts.parser().setSigningKey(JWT_FIRMA).parseClaimsJws(token).getBody().getSubject();
	}

	/**
	 * Devuelve el actor que ha hecho login: un Usuario o un Administrador segun su
	 * rol (switch por rol, como en el ejemplo del profe). Se usa asi: Usuario u = jwtUtils.userLogin(); (si el rol no coincide
	 * salta ClassCastException). Llamarlo dentro de un metodo @Transactional.
	 */
	@SuppressWarnings("unchecked")
	public <T> T userLogin() {
		if (SecurityContextHolder.getContext().getAuthentication() == null) {
			return null;
		}
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		if (!StringUtils.hasText(username) || "anonymousUser".equals(username)) {
			return null;
		}
		Optional<Actor> actorO = actorService.findByNombreUsuario(username);
		if (actorO.isEmpty()) {
			return null;
		}
		Actor actor = actorO.get();
		switch (actor.getRol()) {
		case ADMINISTRADOR:
			return (T) administradorService.findByNombreUsuario(username).orElse(null);
		case USUARIO:
			return (T) usuarioService.findByNombreUsuario(username).orElse(null);
		default:
			return null;
		}
	}
}
