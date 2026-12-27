package springboot.psp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import springboot.psp.entity.Administrador;
import springboot.psp.service.AdministradorService;

@RestController
@RequestMapping("/users/Admin")
public class AdministradorController {
	@Autowired
	AdministradorService administradorService;
}
