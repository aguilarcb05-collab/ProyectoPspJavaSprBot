package springboot.psp.service;

import org.springframework.stereotype.Service;

@Service
public class SolicitudService {

	// 3. a. Solicitar su inscripción en actividades, consultar el estado de sus solicitudes y
	//       cancelar aquellas que se encuentren en estado "PENDIENTE".
	//       RNF: una sola solicitud por usuario y actividad; no superar el máximo de participantes;
	//            no solicitar con el plazo cerrado; la solicitud nace en estado PENDIENTE.
	// 3. b. Añadir una valoración sobre una actividad en la que haya participado una vez que
	//       esta haya finalizado: solo la suya, solicitud APROBADA y actividad FINALIZADA.
	// 4. c. Consultar las solicitudes de inscripción, pudiendo consultarlas, aprobarlas y rechazarlas.
	//       RNF: no aprobar si se ha alcanzado el número máximo de participantes.
	// 4. d. Revisar los comentarios realizados por los participantes de las actividades.

}
