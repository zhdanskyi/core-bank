package spring.com.spring_initializer.propuesta.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import spring.com.spring_initializer.propuesta.model.User;

import java.util.Optional;
import java.util.UUID;

/**
 * Usado por AuthService. {@code exported = false}: el starter data-rest del pom publicaría
 * si no este repositorio como /users en la API (con todos los datos de los usuarios).
 */
@RepositoryRestResource(exported = false)
public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByNif(String nif);

    Optional<User> findByEmailIgnoreCase(String email);

    boolean existsByNif(String nif);

    boolean existsByEmailIgnoreCase(String email);
}
