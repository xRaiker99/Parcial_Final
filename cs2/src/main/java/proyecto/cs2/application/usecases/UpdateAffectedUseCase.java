package proyecto.cs2.application.usecases;

import proyecto.cs2.domain.model.Affected;
import proyecto.cs2.domain.ports.AffectedPort;

public class UpdateAffectedUseCase {

    private final AffectedPort affectedPort;

    public UpdateAffectedUseCase(AffectedPort affectedPort) {
        this.affectedPort = affectedPort;
    }

    public Affected execute(Affected affected) {
        return affectedPort.update(affected);
    }
}