package spring.com.spring_initializer.propuesta.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.transaction.annotation.Transactional;
import spring.com.spring_initializer.propuesta.model.IdempotencyKey;

import java.time.Instant;

/** Usado por TransferService (RB-002). La PK es la propia clave (String). */
@RepositoryRestResource(exported = false)
public interface IdempotencyKeyRepository extends JpaRepository<IdempotencyKey, String> {

    /** Limpieza opcional de claves antiguas (p. ej. desde un @Scheduled). */
    @Transactional
    long deleteByCreatedAtBefore(Instant limit);
}
