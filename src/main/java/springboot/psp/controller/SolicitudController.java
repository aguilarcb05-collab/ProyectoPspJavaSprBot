package springboot.psp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/solicitudes")
public class SolicitudController {

    
    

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
