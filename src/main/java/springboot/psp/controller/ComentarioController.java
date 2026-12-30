package springboot.psp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import springboot.psp.entity.Comentario;
import springboot.psp.service.ComentarioService;

@RestController
@RequestMapping()
public class ComentarioController {

	@Autowired
	ComentarioService comentarioService;
	
	
	//3b
	@PostMapping("/solicitudes/{idSolicitud}/comentario")
	public ResponseEntity<?> createComentarioValoracion(@PathVariable int idSolicitud,@RequestBody Comentario comentario){
		int valor=comentarioService.createComentarioValoracion(idSolicitud, comentario);
		if (valor == 0) {
			return ResponseEntity.status(HttpStatus.CREATED).build();
		} else if (valor == -1) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		} else if (valor == -4) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
		} else if (valor == -2 || valor == -5) {
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		} else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
	}
	
	//4d
	@GetMapping("/solicitudes/comentarios")
	public ResponseEntity<?> findAll(){
		return ResponseEntity.ok(comentarioService.findAll());
	}
}
