package proyecto.cs2.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import proyecto.cs2.application.usecases.CreateAffectedUseCase;
import proyecto.cs2.application.usecases.GetAffectedUseCase;
import proyecto.cs2.application.usecases.GetAllAffectedUseCase;
import proyecto.cs2.application.usecases.UpdateAffectedUseCase;
import proyecto.cs2.domain.ports.AffectedPort;

@Configuration
public class BeanConfiguration {

    @Bean
    public CreateAffectedUseCase createAffectedUseCase(
            AffectedPort affectedPort) {
        return new CreateAffectedUseCase(affectedPort);
    }

    @Bean
    public GetAffectedUseCase getAffectedUseCase(
            AffectedPort affectedPort) {
        return new GetAffectedUseCase(affectedPort);
    }

    @Bean
    public GetAllAffectedUseCase getAllAffectedUseCase(
            AffectedPort affectedPort) {
        return new GetAllAffectedUseCase(affectedPort);
    }

    @Bean
    public UpdateAffectedUseCase updateAffectedUseCase(
            AffectedPort affectedPort) {
        return new UpdateAffectedUseCase(affectedPort);
    }
}