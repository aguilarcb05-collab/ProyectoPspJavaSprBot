package springboot.psp.security;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import jakarta.servlet.http.HttpServletResponse;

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
		//modificacion de cors para usar con angular
		.cors(cors -> cors.configurationSource(corsConfiguration()))

				.authorizeHttpRequests(auth -> auth
						// Rutas públicas (Aly)
						.requestMatchers("/error").permitAll()
						.requestMatchers(HttpMethod.POST, "/login").permitAll()
						.requestMatchers(HttpMethod.POST, "/users/register").permitAll()
						.requestMatchers(HttpMethod.GET, "/activities", "/activities/*").permitAll()
						.requestMatchers(HttpMethod.GET, "/news", "/news/*").permitAll()

						// Actor autenticado: usuario o administrador
						.requestMatchers("/users/me", "/users/me/export").authenticated()

						// Administrador
						.requestMatchers(HttpMethod.GET, "/users").hasAuthority("ADMINISTRADOR")

						// Actividades (Jaime)
						.requestMatchers(HttpMethod.POST, "/activities/*/solicitudes").hasAuthority("USUARIO")
						.requestMatchers(HttpMethod.POST, "/activities").hasAuthority("ADMINISTRADOR")
						.requestMatchers(HttpMethod.PUT, "/activities/*").hasAuthority("ADMINISTRADOR")
						.requestMatchers(HttpMethod.DELETE, "/activities/*").hasAuthority("ADMINISTRADOR")

						// Solicitudes y comentarios (Carlos)
						.requestMatchers(HttpMethod.GET, "/solicitudes/mis").hasAuthority("USUARIO")
						.requestMatchers(HttpMethod.GET, "/solicitudes/comentarios").hasAuthority("ADMINISTRADOR")
						.requestMatchers(HttpMethod.POST, "/solicitudes/*/comentario").hasAuthority("USUARIO")
						.requestMatchers(HttpMethod.DELETE, "/solicitudes/*").hasAuthority("USUARIO")
						.requestMatchers(HttpMethod.GET, "/solicitudes").hasAuthority("ADMINISTRADOR")
						.requestMatchers(HttpMethod.GET, "/solicitudes/*").hasAuthority("ADMINISTRADOR")
						.requestMatchers(HttpMethod.PUT, "/solicitudes/*/aprobar").hasAuthority("ADMINISTRADOR")
						.requestMatchers(HttpMethod.PUT, "/solicitudes/*/rechazar").hasAuthority("ADMINISTRADOR")
						// Noticias (Javier)
						.requestMatchers(HttpMethod.POST, "/news").hasAuthority("ADMINISTRADOR")
						.requestMatchers(HttpMethod.PUT, "/news/*").hasAuthority("ADMINISTRADOR")
						.requestMatchers(HttpMethod.DELETE, "/news/*").hasAuthority("ADMINISTRADOR")
						.anyRequest().authenticated())
				.exceptionHandling(ex -> ex
						.authenticationEntryPoint((request, response, authException) -> response
								.sendError(HttpServletResponse.SC_UNAUTHORIZED))
						.accessDeniedHandler((request, response, accessDeniedException) -> response
								.sendError(HttpServletResponse.SC_FORBIDDEN)))
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.addFilterBefore(JWTAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
	//Metodo Cors para usar angular y llegen las peticiones con los datos
	@Bean
	public CorsConfigurationSource corsConfiguration() {
		CorsConfiguration conf = new CorsConfiguration();
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		// Permitir peticiones desde cualquier origen (frontend)
		conf.setAllowedOriginPatterns(List.of("*"));
		// Permitir estos métodos HTTP
		conf.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
		// Permitir estas cabeceras en las peticiones
		conf.setAllowedHeaders(List.of("Authorization", "Content-Type"));
		// Permitir enviar cookies o credenciales en las peticiones
		conf.setAllowCredentials(true);
		// Asociar esta configuración a todas las rutas (/**)
		source.registerCorsConfiguration("/**", conf);
		return source;
	}
}
