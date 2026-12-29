package springboot.psp.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import springboot.psp.entity.ActorLogin;
import springboot.psp.security.JWTUtils;

@RestController
public class ActorController {

	@Autowired
	private AuthenticationManager authenticationManager;
	@Autowired
	private JWTUtils jwtUtils;

	// POST /login
	@PostMapping("/login")
	public ResponseEntity<Map<String, String>> login(@RequestBody ActorLogin actorLogin) {
		try {
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(actorLogin.getNombreUsuario(), actorLogin.getContrasena()));
			SecurityContextHolder.getContext().setAuthentication(authentication);
			String token = jwtUtils.generateToken(authentication);
			String rol = authentication.getAuthorities().iterator().next().getAuthority();

			Map<String, String> response = new HashMap<>();
			response.put("token", token);
			response.put("rol", rol);
			return ResponseEntity.ok(response);
		} catch (AuthenticationException e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}
	}
}