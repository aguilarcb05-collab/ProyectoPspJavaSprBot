package springboot.psp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springboot.psp.repository.NoticiaRepository;

@Service
public class NoticiaService {
	@Autowired
	NoticiaRepository noticiaRepository;

	// 1.c Acceder a las noticias publicadas (público).
	// 4.e Crear, consultar, modificar y eliminar noticias (administrador).
	// 1. c. Acceder a las noticias publicadas.
	// 4. e. Gestionar las noticias, pudiendo crearlas, consultarlas, modificarlas y eliminarlas.

}
