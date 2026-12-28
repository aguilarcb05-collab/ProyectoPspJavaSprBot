package springboot.psp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import springboot.psp.entity.Actividad;
import springboot.psp.entity.Solicitud;
import springboot.psp.entity.TipoEstadoSolicitud;
import springboot.psp.entity.Usuario;

@Repository
public interface SolicitudRepository extends JpaRepository<Solicitud, Integer> {

	boolean existsByUsuarioAndActividad(Usuario usuario, Actividad actividad);

	// Jaime (3.a solicitar y 4.b borrar actividad)
	long countByActividadAndTipoSolicitud(Actividad actividad, TipoEstadoSolicitud tipoSolicitud);

	void deleteByActividad(Actividad actividad);

	// Carlos
	@Modifying
	@Query("delete from Solicitud s where s.usuario.id = :usuarioId")
	void deleteByUsuarioId(@Param("usuarioId") int usuarioId);
}
