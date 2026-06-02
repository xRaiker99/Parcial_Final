package proyecto.cs2.application.usecases;

import proyecto.cs2.domain.model.Affected;
import proyecto.cs2.domain.ports.AffectedPort;

import java.util.List;

public class GetAllAffectedUseCase {

    private final AffectedPort affectedPort;

    public GetAllAffectedUseCase(AffectedPort affectedPort) {
        this.affectedPort = affectedPort;
    }

    public List<Affected> execute() {
        return affectedPort.findAll();
    }
}