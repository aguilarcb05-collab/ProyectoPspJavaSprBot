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
	//      ▪ Listar actividades: GET /activities
	//      ▪ Ver una actividad: GET /activities/{id}

	// 4. Un actor autenticado como administrador deberá ser capaz de
	//   b. Administrar las actividades, pudiendo crearlas, consultarlas, modificarlas y eliminarlas.
	//      ▪ Crear una actividad: POST /activities
	//      ▪ Consultar actividades: las mismas rutas públicas GET /activities y GET /activities/{id}
	//      ▪ Modificar una actividad: PUT /activities/{id}
	//      ▪ Eliminar una actividad: DELETE /activities/{id}

	// 3. Un actor autenticado como usuario deberá ser capaz de
	//   a. Solicitar su inscripción en actividades.
	//      ▪ POST /activities/{id}/solicitudes (lo implementa SolicitudController)

}
