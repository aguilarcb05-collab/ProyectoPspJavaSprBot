package springboot.psp.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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
    	return ResponseEntity.ok("Solicitudes: "+solicitudService.findAllMe());
    }
    
    
    //3a.c
    @DeleteMapping("/{idSolicitud}")
    public ResponseEntity<?> deleteBySolicitudPendiente(int idSolicitud){
    	int valor=solicitudService.deleteBySolicitudPendiente(idSolicitud);
    	if(valor>=0) {
    		return ResponseEntity.ok("Solicitud cancelada");
    	} else if(valor==-1){
    		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    	} else {
    		return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    	}
    }
    

    
    
    //4c.a
    @GetMapping()
    public ResponseEntity<?> findAll(){
    	return ResponseEntity.ok("Solicitudes: "+solicitudService.findAll());
    }
    
    //4c.b
    @GetMapping("/{idSolicitud}")
    public ResponseEntity<?> findById(int idSolicitud){
    	Optional<Solicitud> solicitudEncontrada=solicitudService.findById(idSolicitud);
    	if(solicitudEncontrada.isEmpty()) {
    		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    	}else {
    		return ResponseEntity.ok(solicitudEncontrada.get());
    	}
    }
    
    //4c.c
    @PutMapping("/{idSolicitud}/aprobar")
    public ResponseEntity<?> aprove(int idSolicitud){
    	int valor=solicitudService.aprove(idSolicitud);
    	if(valor>=0) {
    		return ResponseEntity.ok("SOLICITUD APROBADA");
    	}else if(valor==-1){
    		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    	} else {
    		return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    	}
    }
    //4c.d
    @PutMapping("/{idSolicitud}/rechazar")
    public ResponseEntity<?> disaprove(int idSolicitud){
    	int valor=solicitudService.disaprove(idSolicitud);
    	if(valor>=0) {
    		return ResponseEntity.ok("SOLICITUD RECHAZADA");
    	}else if(valor==-1){
    		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    	}else {
    		return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    	}
    }
    
    
    //4d
    
    
    
    
    
    
	// 3. Un actor autenticado como usuario deberá ser capaz de
	//   a. Consultar el estado de sus solicitudes y cancelar aquellas que se encuentren en estado "PENDIENTE".
	//      GET    /solicitudes/mis             (USUARIO)
	//      DELETE /solicitudes/{id}            (USUARIO, solo las suyas y en estado PENDIENTE)
	//   b. Añadir una valoración sobre una actividad en la que haya participado una vez que esta haya finalizado.
	//      PUT  /solicitudes/{id}/comentario   (USUARIO, solo la suya, solicitud APROBADA y actividad FINALIZADA)
	//      body: {"comentario": "texto"}

	// 4. Un actor autenticado como administrador deberá ser capaz de
	//   c. Consultar las solicitudes de inscripción, pudiendo consultarlas, aprobarlas y rechazarlas.
	//      GET  /solicitudes                   (ADMINISTRADOR)
	//      GET  /solicitudes/{id}              (ADMINISTRADOR)
	//      PUT  /solicitudes/{id}/aprobar      (ADMINISTRADOR, no si se ha alcanzado el máximo de participantes)
	//      PUT  /solicitudes/{id}/rechazar     (ADMINISTRADOR)
	//   d. Revisar los comentarios realizados por los participantes de las actividades.
	//      GET  /solicitudes/comentarios       (ADMINISTRADOR; solicitudes con comentario)
}
