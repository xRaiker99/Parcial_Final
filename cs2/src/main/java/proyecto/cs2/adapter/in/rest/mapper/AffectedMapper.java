package proyecto.cs2.adapter.in.rest.mapper;

import proyecto.cs2.adapter.in.rest.request.CreateAffectedRequest;
import proyecto.cs2.adapter.in.rest.response.AffectedResponse;
import proyecto.cs2.domain.model.Affected;
import proyecto.cs2.domain.model.enums.AffectedStatus;
import proyecto.cs2.domain.model.enums.ThreatLevel;

public class AffectedMapper {

    public static Affected toDomain(CreateAffectedRequest request) {

        Affected affected = new Affected();

        affected.setName(request.getName());
        affected.setAlias(request.getAlias());
        affected.setLocation(request.getLocation());

        affected.setThreatLevel(
                ThreatLevel.valueOf(
                        request.getThreatLevel().toUpperCase()));

        affected.setStatus(
                AffectedStatus.valueOf(
                        request.getStatus().toUpperCase()));

        return affected;
    }

    public static AffectedResponse toResponse(Affected affected) {

        AffectedResponse response = new AffectedResponse();

        response.setId(affected.getId());
        response.setName(affected.getName());
        response.setAlias(affected.getAlias());
        response.setLocation(affected.getLocation());

        response.setThreatLevel(
                affected.getThreatLevel().name());

        response.setStatus(
                affected.getStatus().name());

        return response;
    }
}