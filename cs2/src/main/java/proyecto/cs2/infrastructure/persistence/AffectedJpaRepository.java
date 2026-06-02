package proyecto.cs2.infrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AffectedJpaRepository extends JpaRepository<AffectedEntity, Long> {
}

