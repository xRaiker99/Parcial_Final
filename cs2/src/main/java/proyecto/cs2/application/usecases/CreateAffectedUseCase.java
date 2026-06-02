package proyecto.cs2.application.usecases;

import proyecto.cs2.domain.model.Affected;
import proyecto.cs2.domain.ports.AffectedPort;

public class CreateAffectedUseCase {

    private final AffectedPort affectedPort;

    public CreateAffectedUseCase(AffectedPort affectedPort) {
        this.affectedPort = affectedPort;
    }

    public Affected execute(Affected affected) {
        return affectedPort.save(affected);
    }
}