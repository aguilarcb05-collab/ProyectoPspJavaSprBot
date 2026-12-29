package springboot.psp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
	public ResponseEntity<?> createComentarioValoracion(int idSolicitud, Comentario comentario){
		int valor=comentarioService.createComentarioValoracion(idSolicitud, comentario);
		if(valor>=0) {
			return ResponseEntity.ok("COMENTARIO CREADO CON VALORACION: "+comentario.getValoracion());
		}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
	}
	
	//4d
	@GetMapping("/solicitudes/comentarios")
	public ResponseEntity<?> findAll(){
		return ResponseEntity.ok("COMENTARIOS: "+comentarioService.findAll());
	}
}
