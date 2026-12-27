package springboot.psp.service;

import org.springframework.stereotype.Service;

@Service
public class ActividadService {

	// 1. b. Consultar las actividades disponibles y su información.
	// 4. b. Administrar las actividades, pudiendo crearlas, consultarlas, modificarlas y eliminarlas.
	//       Al eliminar una actividad hay que borrar antes sus solicitudes (no hay cascade).
	// RNF: estado ABIERTA / CERRADA / FINALIZADA; la hora de fin es posterior a la de inicio;
	//      el máximo de participantes es mayor que 0.

}
