package springboot.psp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/solicitudes")
public class SolicitudController {

<<<<<<< HEAD
    
    
} 
=======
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
>>>>>>> refs/heads/main
