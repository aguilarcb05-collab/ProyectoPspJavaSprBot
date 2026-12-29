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
import org.springframework.web.bind.annotation.PostMapping;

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
		return http.build();
	}
}
