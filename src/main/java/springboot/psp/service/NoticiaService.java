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
}
