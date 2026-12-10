package spring.com.spring_initializer.propuesta;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import spring.com.spring_initializer.propuesta.model.User;
import spring.com.spring_initializer.propuesta.repository.UserRepository;

/**
 * PROPUESTA (diagrama 04) — punto de entrada de todo el paquete {@code propuesta}.
 *
 * <p>Aísla este código del resto del proyecto:
 * <ul>
 *   <li>{@code @EntityScan}: Hibernate solo ve las entidades de {@code propuesta.model}
 *       (así no choca con {@code model.User} antiguo).</li>
 *   <li>{@code @EnableJpaRepositories}: Spring Data solo crea los repositorios de
 *       {@code propuesta.repository}.</li>
 *   <li>{@code @PropertySource}: su configuración vive en {@code propuesta.properties},
 *       no en {@code application.properties}.</li>
 * </ul>
 * Para quitar la propuesta: borrar el paquete {@code propuesta/}, {@code propuesta.properties},
 * sus tests y el bloque marcado en {@code pom.xml}. Ver {@code PROPUESTA.md}.
 */
@Configuration
@PropertySource(value = "classpath:propuesta.properties", encoding = "UTF-8")
@EntityScan(basePackageClasses = User.class)
@EnableJpaRepositories(basePackageClasses = UserRepository.class)
public class PropuestaConfig {
}
