package proyecto.cs2.infrastructure.persistence;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "affected")
public class AffectedEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String alias;

    private String threatLevel;

    private String status;

    private String location;

    private LocalDate detectionDate;

    public AffectedEntity() {
    }

    // getters y setters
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

public String getThreatLevel() {
    return threatLevel;
}

public void setThreatLevel(String threatLevel) {
    this.threatLevel = threatLevel;
}

public String getStatus() {
    return status;
}

public void setStatus(String status) {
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