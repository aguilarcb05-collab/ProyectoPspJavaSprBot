package springboot.psp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import springboot.psp.entity.Actor;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Integer> {

	Optional<Actor> findByNombreUsuario(String nombreUsuario);

	Optional<Actor> findByCorreo(String correo);
}
