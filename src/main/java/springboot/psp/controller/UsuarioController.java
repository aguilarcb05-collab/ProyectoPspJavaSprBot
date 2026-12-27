package springboot.psp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import springboot.psp.entity.Actor;
import springboot.psp.entity.Usuario;
import springboot.psp.service.ActorService;
import springboot.psp.service.UsuarioService;

@RestController
@RequestMapping("/users")
public class UsuarioController {

	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private ActorService actorService;

	// 1.a Registrarse: POST /users/register
	@PostMapping("/register")
	public ResponseEntity<Usuario> create(@Valid @RequestBody Usuario usuario) {
		Usuario creado = usuarioService.create(usuario);
		if (creado != null) {
			return ResponseEntity.status(HttpStatus.CREATED).body(creado);
		}
		return ResponseEntity.status(HttpStatus.CONFLICT).build();
	}

	// 2.b Consultar mis datos: GET /users/me
	@GetMapping("/me")
	public ResponseEntity<Actor> getActorLogueado() {
		Actor actor = actorService.getActorLogueado();
		if (actor != null) {
			return ResponseEntity.ok(actor);
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}

	// 2.c Exportar mis datos: GET /users/me/export
	@GetMapping("/me/export")
	public ResponseEntity<Actor> exportarDatos() {
		Actor actor = actorService.exportarDatos();
		if (actor != null) {
			return ResponseEntity.ok(actor);
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}

	// 2.b Editar mis datos: PUT /users/me
	@PutMapping("/me")
	public ResponseEntity<Actor> update(@RequestBody Actor actor) {
		if (actorService.getActorLogueado() == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}
		if (!actorService.datosPersonalesValidos(actor)) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		Actor editado = actorService.update(actor);
		if (editado != null) {
			return ResponseEntity.ok(editado);
		}
		return ResponseEntity.status(HttpStatus.CONFLICT).build();
	}

	// 2.c Eliminar mi perfil: DELETE /users/me
	@DeleteMapping("/me")
	public ResponseEntity<Void> delete() {
		if (actorService.delete()) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	}

	// 4.a Listar usuarios y roles: GET /users
	@GetMapping
	public ResponseEntity<List<Actor>> findAll() {
		return ResponseEntity.ok(actorService.findAll());
	}
}
