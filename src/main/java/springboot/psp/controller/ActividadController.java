package springboot.psp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import springboot.psp.entity.Actividad;
import springboot.psp.service.ActividadService;
import springboot.psp.service.SolicitudService;

@RestController
@RequestMapping("/activities")
public class ActividadController {

	@Autowired
	private ActividadService actividadService;
	@Autowired
	private SolicitudService solicitudService;

	// 1. b. Consultar las actividades disponibles
	//      ▪ Listar actividades: GET /activities (público)
	@GetMapping("")
	public ResponseEntity<List<Actividad>> findDisponibles() {
		return ResponseEntity.status(HttpStatus.OK).body(actividadService.findDisponibles());
	}

	// 1. b. Consultar la información de una actividad
	//      ▪ Ver una actividad: GET /activities/{id} (público)
	@GetMapping("/{id}")
	public ResponseEntity<Actividad> findById(@PathVariable int id) {
		Optional<Actividad> actividadO = actividadService.findById(id);
		if (actividadO.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(actividadO.get());
	}

	// 3. a. Solicitar su inscripción en actividades (USUARIO)
	//      ▪ Solicitar inscripción: POST /activities/{id}/solicitudes
	@PostMapping("/{id}/solicitudes")
	public ResponseEntity<Void> solicitar(@PathVariable int id) {
		int resultado = solicitudService.solicitar(id);
		switch (resultado) {
		case 1:
			return ResponseEntity.status(HttpStatus.CREATED).build();
		case -1:
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		default: // -2 no está abierta, -3 ya solicitada, -4 llena
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}
	}

	// 4. b. Administrar las actividades (ADMINISTRADOR)
	//      ▪ Crear una actividad: POST /activities
	@PostMapping("")
	public ResponseEntity<Actividad> create(@Valid @RequestBody Actividad datos) {
		Actividad creada = actividadService.create(datos);
		if (creada == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		return ResponseEntity.status(HttpStatus.CREATED).body(creada);
	}

	//      ▪ Modificar una actividad: PUT /activities/{id}
	@PutMapping("/{id}")
	public ResponseEntity<Actividad> update(@PathVariable int id, @Valid @RequestBody Actividad datos) {
		if (actividadService.findById(id).isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		if (!actividadService.update(id, datos)) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(actividadService.findById(id).get());
	}

	//      ▪ Eliminar una actividad: DELETE /activities/{id}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable int id) {
		if (actividadService.delete(id)) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}
}
