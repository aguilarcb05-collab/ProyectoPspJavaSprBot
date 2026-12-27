package springboot.psp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import springboot.psp.entity.Actor;
import springboot.psp.repository.ActorRepository;

@Service
public class ActorService implements UserDetailsService {

	@Autowired
	private ActorRepository actorRepository;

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
}
