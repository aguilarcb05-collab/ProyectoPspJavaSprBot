package springboot.psp.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

	@Autowired
	private JWTAuthenticationFilter JWTAuthenticationFilter;

	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration authConf) throws Exception {
		return authConf.getAuthenticationManager();
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	    http.csrf(csrf -> csrf.disable())
	        .authorizeHttpRequests(auth -> auth
				//PARTE JAIME
				// Públicas: consultar actividades disponibles y su información
				.requestMatchers(HttpMethod.GET, "/activities").permitAll()
				.requestMatchers(HttpMethod.GET, "/activities/*").permitAll()
				// USUARIO: solicitar inscripción en una actividad
				.requestMatchers(HttpMethod.POST, "/activities/*/solicitudes").hasAuthority("USUARIO")
				// ADMINISTRADOR: crear, modificar y borrar actividades
				.requestMatchers(HttpMethod.POST, "/activities").hasAuthority("ADMINISTRADOR")
				.requestMatchers(HttpMethod.PUT, "/activities/*").hasAuthority("ADMINISTRADOR")
				.requestMatchers(HttpMethod.DELETE, "/activities/*").hasAuthority("ADMINISTRADOR")
				// =================================
				// TEMPORAL (bloque 5): Aly sustituye esto por las reglas reales por rol
				// y lo termina con .anyRequest().denyAll()
				.anyRequest().denyAll());
		http.addFilterBefore(JWTAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}
}
