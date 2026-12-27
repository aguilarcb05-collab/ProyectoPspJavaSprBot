package springboot.psp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UsuarioController {

	// 1. Un actor no autenticado deberá ser capaz de
	//   a. Registrarse en el sistema.
	//      POST /users/register                (público)  -> 201 / 409 si usuario o correo ya existen

	// 2. Un actor autenticado deberá ser capaz de
	//   b. Consultar y editar sus datos personales.
	//      GET  /users/me                      (USUARIO o ADMINISTRADOR)
	//      PUT  /users/me                      (USUARIO o ADMINISTRADOR)
	//   c. Solicitar la eliminación de su perfil y exportar sus datos personales.
	//      DELETE /users/me                    (USUARIO o ADMINISTRADOR)
	//      GET  /users/me/export               (USUARIO o ADMINISTRADOR)
	//   (el id sale del token con jwtUtils.userLogin(), nunca de la ruta)

	// 4. Un actor autenticado como administrador deberá ser capaz de
	//   a. Revisar los usuarios y sus roles.
	//      GET  /users                         (ADMINISTRADOR)

}
