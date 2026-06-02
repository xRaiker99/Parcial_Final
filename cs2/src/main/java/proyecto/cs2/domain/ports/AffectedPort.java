package proyecto.cs2.domain.ports;

import proyecto.cs2.domain.model.Affected;

import java.util.List;
import java.util.Optional;

public interface AffectedPort {

    Affected save(Affected affected);

    Optional<Affected> findById(Long id);

    List<Affected> findAll();

    Affected update(Affected affected);
}