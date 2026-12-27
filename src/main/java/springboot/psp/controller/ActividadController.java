package springboot.psp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import springboot.psp.service.ActividadService;

@RestController
@RequestMapping("/activities")
public class ActividadController {
	@Autowired
	private ActividadService actividadService;
	
	

	// 1. Un actor no autenticado deberá ser capaz de
	//   b. Consultar las actividades disponibles y su información.
	//      GET  /activities                    (público)
	//      GET  /activities/{id}               (público)

	// 4. Un actor autenticado como administrador deberá ser capaz de
	//   b. Administrar las jornadas, pudiendo crearlas, consultarlas, modificarlas y eliminarlas.
	//      POST   /activities                  (ADMINISTRADOR)
	//      PUT    /activities/{id}             (ADMINISTRADOR)
	//      DELETE /activities/{id}             (ADMINISTRADOR)

	// 3. Un actor autenticado como usuario deberá ser capaz de
	//   a. Solicitar su inscripción en actividades.
	//      POST /activities/{id}/solicitudes   (USUARIO)
	//   (la valoración de la actividad se hace en SolicitudController: el comentario es un atributo de Solicitud)

}
