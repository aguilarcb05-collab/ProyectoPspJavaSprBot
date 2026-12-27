package springboot.psp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UsuarioController {

	// 1. Un actor no autenticado deberá ser capaz de
	//   a. Registrarse en el sistema.
	//      ▪ Registrarse: POST /users/register

	// 2. Un actor autenticado deberá ser capaz de
	//   b. Consultar y editar sus datos personales.
	//      ▪ Consultar mis datos: GET /users/me
	//      ▪ Editar mis datos: PUT /users/me
	//   c. Solicitar la eliminación de su perfil y exportar sus datos personales.
	//      ▪ Eliminar mi perfil: DELETE /users/me
	//      ▪ Exportar mis datos: GET /users/me/export

	// 4. Un actor autenticado como administrador deberá ser capaz de
	//   a. Revisar los usuarios y sus roles.
	//      ▪ Listar usuarios y roles: GET /users

}
