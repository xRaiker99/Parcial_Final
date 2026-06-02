package proyecto.cs2.domain.model;

import proyecto.cs2.domain.model.enums.AffectedStatus;
import proyecto.cs2.domain.model.enums.ThreatLevel;

import java.time.LocalDate;

public class Affected {

    private Long id;
    private String name;
    private String alias;
    private ThreatLevel threatLevel;
    private AffectedStatus status;
    private String location;
    private LocalDate detectionDate;

    public Affected() {
    }

    public Affected(Long id,
                    String name,
                    String alias,
                    ThreatLevel threatLevel,
                    AffectedStatus status,
                    String location,
                    LocalDate detectionDate) {
        this.id = id;
        this.name = name;
        this.alias = alias;
        this.threatLevel = threatLevel;
        this.status = status;
        this.location = location;
        this.detectionDate = detectionDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public ThreatLevel getThreatLevel() {
        return threatLevel;
    }

    public void setThreatLevel(ThreatLevel threatLevel) {
        this.threatLevel = threatLevel;
    }

    public AffectedStatus getStatus() {
        return status;
    }

    public void setStatus(AffectedStatus status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDate getDetectionDate() {
        return detectionDate;
    }

    public void setDetectionDate(LocalDate detectionDate) {
        this.detectionDate = detectionDate;
    }
}