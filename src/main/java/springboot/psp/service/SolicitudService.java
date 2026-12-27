package springboot.psp.service;

import org.springframework.stereotype.Service;

@Service
public class SolicitudService {

	// 3.a Solicitar inscripción en una actividad (USUARIO).
	//     RNF: una sola solicitud por usuario y actividad; no superar el máximo de participantes;
	//     no solicitar con el plazo cerrado; la solicitud nace en estado PENDIENTE.
	// 3.a Consultar el estado de sus solicitudes y cancelar las que estén PENDIENTE (solo las suyas).
	// 3.b Añadir el comentario a su solicitud: solo la suya, solicitud APROBADA y actividad FINALIZADA.
	// 4.d Revisar los comentarios (solicitudes con comentario).
	// 4.c Consultar solicitudes, aprobarlas y rechazarlas (ADMINISTRADOR).
	//     RNF: no aprobar si se ha alcanzado el número máximo de participantes.

}
