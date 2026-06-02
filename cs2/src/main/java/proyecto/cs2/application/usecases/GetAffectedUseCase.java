package proyecto.cs2.application.usecases;

import proyecto.cs2.domain.model.Affected;
import proyecto.cs2.domain.ports.AffectedPort;

public class GetAffectedUseCase {

    private final AffectedPort affectedPort;

    public GetAffectedUseCase(AffectedPort affectedPort) {
        this.affectedPort = affectedPort;
    }

    public Affected execute(Long id) {
        return affectedPort.findById(id)
                .orElseThrow(() -> new RuntimeException("Affected not found"));
    }
}