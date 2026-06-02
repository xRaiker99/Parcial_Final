package proyecto.cs2.adapter.in.controllers;

import org.springframework.web.bind.annotation.*;
import proyecto.cs2.adapter.in.rest.mapper.AffectedMapper;
import proyecto.cs2.adapter.in.rest.request.CreateAffectedRequest;
import proyecto.cs2.adapter.in.rest.request.UpdateAffectedRequest;
import proyecto.cs2.adapter.in.rest.response.AffectedResponse;
import proyecto.cs2.application.usecases.CreateAffectedUseCase;
import proyecto.cs2.application.usecases.GetAffectedUseCase;
import proyecto.cs2.application.usecases.GetAllAffectedUseCase;
import proyecto.cs2.application.usecases.UpdateAffectedUseCase;
import proyecto.cs2.domain.model.Affected;
import proyecto.cs2.domain.model.enums.AffectedStatus;
import proyecto.cs2.domain.model.enums.ThreatLevel;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/affected")
public class AffectedController {

    private final CreateAffectedUseCase createAffectedUseCase;
    private final GetAffectedUseCase getAffectedUseCase;
    private final GetAllAffectedUseCase getAllAffectedUseCase;
    private final UpdateAffectedUseCase updateAffectedUseCase;

    public AffectedController(
            CreateAffectedUseCase createAffectedUseCase,
            GetAffectedUseCase getAffectedUseCase,
            GetAllAffectedUseCase getAllAffectedUseCase,
            UpdateAffectedUseCase updateAffectedUseCase) {

        this.createAffectedUseCase = createAffectedUseCase;
        this.getAffectedUseCase = getAffectedUseCase;
        this.getAllAffectedUseCase = getAllAffectedUseCase;
        this.updateAffectedUseCase = updateAffectedUseCase;
    }

    @PostMapping
    public AffectedResponse create(@RequestBody CreateAffectedRequest request) {

        Affected affected = AffectedMapper.toDomain(request);

        return AffectedMapper.toResponse(
                createAffectedUseCase.execute(affected));
    }

    @GetMapping("/{id}")
    public AffectedResponse findById(@PathVariable Long id) {

        return AffectedMapper.toResponse(
                getAffectedUseCase.execute(id));
    }

    @GetMapping
    public List<AffectedResponse> findAll() {

        return getAllAffectedUseCase.execute()
                .stream()
                .map(AffectedMapper::toResponse)
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public AffectedResponse update(
            @PathVariable Long id,
            @RequestBody UpdateAffectedRequest request) {

        Affected affected = getAffectedUseCase.execute(id);

        affected.setAlias(request.getAlias());
        affected.setLocation(request.getLocation());

        affected.setThreatLevel(
                ThreatLevel.valueOf(
                        request.getThreatLevel().toUpperCase()));

        affected.setStatus(
                AffectedStatus.valueOf(
                        request.getStatus().toUpperCase()));

        return AffectedMapper.toResponse(
                updateAffectedUseCase.execute(affected));
    }
}