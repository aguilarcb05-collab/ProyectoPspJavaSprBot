package springboot.psp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import springboot.psp.service.AdministradorService;

@RestController
@RequestMapping("/admin")
public class AdministradorController {
	@Autowired
	AdministradorService administradorService;

	// 4. Un actor autenticado como administrador deberá ser capaz de
	//   a. Revisar los usuarios y sus roles.        -> GET /users (UsuarioController)
	//   b. Administrar las actividades.             -> ActividadController
	//   c. Consultar, aprobar y rechazar solicitudes -> SolicitudController
	//   d. Revisar los comentarios.                 -> GET /solicitudes/comentarios (SolicitudController)
	//   e. Gestionar las noticias.                  -> NoticiaController
	// Este controlador queda libre por si el grupo quiere agrupar aquí algo propio del administrador.

}
