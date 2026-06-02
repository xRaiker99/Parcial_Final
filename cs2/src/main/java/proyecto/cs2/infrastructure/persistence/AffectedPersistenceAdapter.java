package proyecto.cs2.infrastructure.persistence;

import org.springframework.stereotype.Component;
import proyecto.cs2.domain.model.Affected;
import proyecto.cs2.domain.model.enums.AffectedStatus;
import proyecto.cs2.domain.model.enums.ThreatLevel;
import proyecto.cs2.domain.ports.AffectedPort;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class AffectedPersistenceAdapter implements AffectedPort {

    private final AffectedJpaRepository repository;

    public AffectedPersistenceAdapter(AffectedJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Affected save(Affected affected) {

        AffectedEntity entity = toEntity(affected);

        AffectedEntity saved = repository.save(entity);

        return toDomain(saved);
    }

    @Override
    public Optional<Affected> findById(Long id) {

        return repository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public List<Affected> findAll() {

        return repository.findAll()
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Affected update(Affected affected) {

        AffectedEntity entity = toEntity(affected);

        AffectedEntity updated = repository.save(entity);

        return toDomain(updated);
    }

    private AffectedEntity toEntity(Affected affected) {

        AffectedEntity entity = new AffectedEntity();

        entity.setId(affected.getId());
        entity.setName(affected.getName());
        entity.setAlias(affected.getAlias());
        entity.setLocation(affected.getLocation());

        if (affected.getThreatLevel() != null) {
            entity.setThreatLevel(affected.getThreatLevel().name());
        }

        if (affected.getStatus() != null) {
            entity.setStatus(affected.getStatus().name());
        }

        entity.setDetectionDate(affected.getDetectionDate());

        return entity;
    }

    private Affected toDomain(AffectedEntity entity) {

        Affected affected = new Affected();

        affected.setId(entity.getId());
        affected.setName(entity.getName());
        affected.setAlias(entity.getAlias());
        affected.setLocation(entity.getLocation());

        if (entity.getThreatLevel() != null) {
            affected.setThreatLevel(
                    ThreatLevel.valueOf(entity.getThreatLevel()));
        }

        if (entity.getStatus() != null) {
            affected.setStatus(
                    AffectedStatus.valueOf(entity.getStatus()));
        }

        affected.setDetectionDate(entity.getDetectionDate());

        return affected;
    }
}