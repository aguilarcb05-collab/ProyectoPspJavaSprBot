package springboot.psp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DatosIniciales implements CommandLineRunner {

	@Autowired
	private AdministradorService administradorService;

	@Override
	public void run(String... args) {
		administradorService.crearAdministradorInicial();
	}
}
