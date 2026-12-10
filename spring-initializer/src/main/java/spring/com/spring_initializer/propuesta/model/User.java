package spring.com.spring_initializer.propuesta.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

/** Tabla {@code users} del ERD (diagrama 06). */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /** NIF del DNIe (mTLS). Nulo si el usuario entró solo con Google. Único. */
    @Column(unique = true, length = 9)
    private String nif;

    @Column(nullable = false, unique = true, length = 254)
    private String email;

    /** Nullable: con OAuth2 o mTLS no hay contraseña (ERD). */
    @Column(name = "password_hash")
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "roles", nullable = false, length = 20)
    private Role role;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    public static User newClient(String nif, String email) {
        User u = new User();
        u.nif = nif;
        u.email = email;
        u.role = Role.CLIENTE;
        return u;
    }

    @PrePersist
    void onCreate() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
    }
}
