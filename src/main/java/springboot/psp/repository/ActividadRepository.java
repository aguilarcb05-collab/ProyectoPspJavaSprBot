package springboot.psp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import springboot.psp.entity.Actividad;
import springboot.psp.entity.TipoEstadoActividad;

@Repository
public interface ActividadRepository extends JpaRepository<Actividad, Integer>{

	List<Actividad> findByEstadoActividad(TipoEstadoActividad estadoActividad);

}
