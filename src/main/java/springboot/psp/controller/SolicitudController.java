package springboot.psp.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.val;
import springboot.psp.entity.Solicitud;
import springboot.psp.service.SolicitudService;

@RestController
@RequestMapping("/solicitudes")
public class SolicitudController {
	@Autowired
	SolicitudService solicitudService;

	//3a.b
    @GetMapping("/mis")
    public ResponseEntity<?> findAllMe(){
    	return ResponseEntity.ok(solicitudService.findAllMe());
    }
    
    
    //3a.c
    @DeleteMapping("/{idSolicitud}")
    public ResponseEntity<?> deleteBySolicitudPendiente(@PathVariable int idSolicitud){
    	int valor=solicitudService.deleteBySolicitudPendiente(idSolicitud);
    	if(valor>=0) {
    		return ResponseEntity.noContent().build();
    	} else if (valor == -1) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		} else if (valor == -3) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
		} else {
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}
    }
    

    
    
    //4c.a
    @GetMapping()
    public ResponseEntity<?> findAll(){
    	return ResponseEntity.ok(solicitudService.findAll());
    }
    
    //4c.b
    @GetMapping("/{idSolicitud}")
    public ResponseEntity<?> findById(@PathVariable int idSolicitud){
    	Optional<Solicitud> solicitudEncontrada=solicitudService.findById(idSolicitud);
    	if(solicitudEncontrada.isEmpty()) {
    		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    	}else {
    		return ResponseEntity.ok(solicitudEncontrada.get());
    	}
    }
    
    //4c.c
    @PutMapping("/{idSolicitud}/aprobar")
    public ResponseEntity<?> aprove(@PathVariable int idSolicitud){
    	int valor=solicitudService.aprove(idSolicitud);
    	if(valor>=0) {
    		return ResponseEntity.ok().build();
    	}else if(valor==-1){
    		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    	} else {
    		return ResponseEntity.status(HttpStatus.CONFLICT).build();
    	}
    }
    //4c.d
    @PutMapping("/{idSolicitud}/rechazar")
    public ResponseEntity<?> disaprove(@PathVariable int idSolicitud){
    	int valor=solicitudService.disaprove(idSolicitud);
    	if (valor == 0) {
			return ResponseEntity.ok().build();
		} else if (valor == -1) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		} else {
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}
    }
    
    
    //4d
    
    
    
    
    
    
	// 3. Un actor autenticado como usuario deberá ser capaz de
	//   a. Solicitar su inscripción en actividades, consultar el estado de sus solicitudes y
	//      cancelar aquellas que se encuentren en estado "PENDIENTE".
	//      ▪ Solicitar inscripción: POST /activities/{id}/solicitudes
	//      ▪ Consultar el estado de mis solicitudes: GET /solicitudes/mis
	//      ▪ Cancelar una solicitud PENDIENTE: DELETE /solicitudes/{id}
	//   b. Añadir una valoración sobre una actividad en la que haya participado una vez que
	//      esta haya finalizado.
	//      ▪ Añadir mi comentario: PUT /solicitudes/{id}/comentario

	// 4. Un actor autenticado como administrador deberá ser capaz de
	//   c. Consultar las solicitudes de inscripción, pudiendo consultarlas, aprobarlas y rechazarlas.
	//      ▪ Listar solicitudes: GET /solicitudes
	//      ▪ Ver una solicitud: GET /solicitudes/{id}
	//      ▪ Aprobar una solicitud: PUT /solicitudes/{id}/aprobar
	//      ▪ Rechazar una solicitud: PUT /solicitudes/{id}/rechazar
	//   d. Revisar los comentarios realizados por los participantes de las actividades.
	//      GET  /solicitudes/comentarios       (ADMINISTRADOR; solicitudes con comentario)
	//      ▪ Listar comentarios: GET /solicitudes/comentarios

}
