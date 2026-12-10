package spring.com.spring_initializer.propuesta.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import spring.com.spring_initializer.propuesta.model.Account;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/** Usado por AccountService y TransferService. */
@RepositoryRestResource(exported = false)
public interface AccountRepository extends JpaRepository<Account, UUID> {

    List<Account> findByUserIdOrderByCreatedAtAsc(UUID userId);

    boolean existsByNumber(String number);

    /**
     * Solo el id del titular, sin cargar la entidad. TransferService lo usa ANTES de bloquear:
     * si cargara la Account aquí, Hibernate la guardaría en caché y el SELECT ... FOR UPDATE
     * posterior devolvería el saldo viejo en lugar del bloqueado.
     */
    @Query("select a.user.id from Account a where a.id = :id")
    Optional<UUID> findOwnerIdById(@Param("id") UUID id);

    /** Igual que el anterior: resolver el número de la cuenta destino sin cargarla. */
    @Query("select a.id from Account a where a.number = :number")
    Optional<UUID> findIdByNumber(@Param("number") String number);

    /** SELECT ... FOR UPDATE: bloquea la fila hasta el commit (RB-003). */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select a from Account a where a.id = :id")
    Optional<Account> findByIdForUpdate(@Param("id") UUID id);
}
