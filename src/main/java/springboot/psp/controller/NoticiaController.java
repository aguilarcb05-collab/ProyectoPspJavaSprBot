package springboot.psp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import springboot.psp.service.NoticiaService;

@RestController
@RequestMapping("/news")
public class NoticiaController {
	@Autowired
	private NoticiaService noticiaService;

	// 1. Un actor no autenticado deberá ser capaz de
	//   c. Acceder a las noticias publicadas.
	//      ▪ Listar noticias: GET /news
	//      ▪ Ver una noticia: GET /news/{id}

	// 4. Un actor autenticado como administrador deberá ser capaz de
	//   e. Gestionar las noticias, pudiendo crearlas, consultarlas, modificarlas y eliminarlas.
	//      ▪ Crear una noticia: POST /news
	//      ▪ Consultar noticias: las mismas rutas públicas GET /news y GET /news/{id}
	//      ▪ Modificar una noticia: PUT /news/{id}
	//      ▪ Eliminar una noticia: DELETE /news/{id}

}
