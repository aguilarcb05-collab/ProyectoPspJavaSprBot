package springboot.psp.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.bind.annotation.PostMapping;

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
	        .authorizeHttpRequests(auth -> auth
	        
	        //ROL DE USUARIO
	        //3a.a
	        		
	        //3a.b
	        .requestMatchers(HttpMethod.GET, "/solicitudes/mis").hasRole("USUARIO")
	        //3a.c
	        .requestMatchers(HttpMethod.DELETE, "/solicitudes/*").hasRole("USUARIO")
			//3b
	        .requestMatchers(HttpMethod.POST, "/solicitudes/*/comentario").hasRole("USUARIO")
	        
	        //ROL DE ADMINISTRADOR
	        //4c.a
	        .requestMatchers(HttpMethod.GET, "/solicitudes").hasRole("ADMINISTRADOR")
	        //4c.b
	        .requestMatchers(HttpMethod.GET, "/solicitudes/*").hasRole("ADMINISTRADOR")
	        //4c.c
	        .requestMatchers(HttpMethod.PUT, "/solicitudes/*/aprobar").hasRole("ADMINISTRADOR")
	        //4c.d
	        .requestMatchers(HttpMethod.PUT, "/solicitudes/*/rechazar").hasRole("ADMINISTRADOR")
	        //4d
	        .requestMatchers(HttpMethod.GET, "/solicitudes/comentarios").hasRole("ADMINISTRADOR")
	        
	        //CARLOS HE HECHO 3A.B 3A.C 3B, 4C ENTERO, 4D
	        .anyRequest().denyAll());
		http.addFilterBefore(JWTAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
		http.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(auth -> auth
						// Rutas públicas
						.requestMatchers("/error").permitAll()
						.requestMatchers(HttpMethod.POST, "/login").permitAll()
						.requestMatchers(HttpMethod.POST, "/users/register").permitAll()
						.requestMatchers(HttpMethod.GET, "/activities", "/activities/*").permitAll()
						.requestMatchers(HttpMethod.GET, "/news", "/news/*").permitAll()

						// Actor autenticado: usuario o administrador
						.requestMatchers("/users/me", "/users/me/export").authenticated()

						// Administrador
						.requestMatchers(HttpMethod.GET, "/users").hasAuthority("ADMINISTRADOR")

						// Actividades (Jaime): inscripción solo USUARIO; crear, modificar y borrar solo ADMINISTRADOR
						.requestMatchers(HttpMethod.POST, "/activities/*/solicitudes").hasAuthority("USUARIO")
						.requestMatchers(HttpMethod.POST, "/activities").hasAuthority("ADMINISTRADOR")
						.requestMatchers(HttpMethod.PUT, "/activities/*").hasAuthority("ADMINISTRADOR")
						.requestMatchers(HttpMethod.DELETE, "/activities/*").hasAuthority("ADMINISTRADOR")

						// El resto exige token. Cada compañero añade el rol de sus rutas.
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
}
