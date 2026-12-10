package spring.com.spring_initializer.propuesta.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import spring.com.spring_initializer.propuesta.model.Transaction;

import java.util.Optional;
import java.util.UUID;

/** Usado por TransactionService (historial paginado) y TransferService (guardar). */
@RepositoryRestResource(exported = false)
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    @Query(value = """
            select t from Transaction t
            where t.fromAccount.id = :accountId or t.toAccount.id = :accountId
            order by t.createdAt desc, t.id desc
            """,
            countQuery = """
            select count(t) from Transaction t
            where t.fromAccount.id = :accountId or t.toAccount.id = :accountId
            """)
    Page<Transaction> findHistory(@Param("accountId") UUID accountId, Pageable pageable);

    /** Un movimiento solo es visible si una de sus dos cuentas es del usuario. */
    @Query("""
            select t from Transaction t
            left join t.fromAccount f
            left join t.toAccount d
            where t.id = :id and (f.user.id = :userId or d.user.id = :userId)
            """)
    Optional<Transaction> findByIdVisibleTo(@Param("id") UUID id, @Param("userId") UUID userId);
}
