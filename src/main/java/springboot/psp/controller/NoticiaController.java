package springboot.psp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/news")
public class NoticiaController {
	@Autowired
	private NoticiaService noticiaService;
}

	// 1. Un actor no autenticado deberá ser capaz de
	//   c. Acceder a las noticias publicadas.
	//      GET  /news                          (público)
	//      GET  /news/{id}                     (público)

	// 4. Un actor autenticado como administrador deberá ser capaz de
	//   e. Gestionar las noticias, pudiendo crearlas, consultarlas, modificarlas y eliminarlas.
	//      POST   /news                        (ADMINISTRADOR)
	//      PUT    /news/{id}                   (ADMINISTRADOR)
	//      DELETE /news/{id}                   (ADMINISTRADOR)

}
>>>>>>> refs/heads/main
