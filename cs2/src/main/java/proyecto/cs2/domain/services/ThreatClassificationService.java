package proyecto.cs2.domain.services;

import proyecto.cs2.domain.model.enums.ThreatLevel;

public class ThreatClassificationService {

    public ThreatLevel classifyThreat(int strengthLevel, int aggressionLevel) {

        int score = strengthLevel + aggressionLevel;

        if (score >= 180) {
            return ThreatLevel.CRITICAL;
        }

        if (score >= 140) {
            return ThreatLevel.HIGH;
        }

        if (score >= 100) {
            return ThreatLevel.MEDIUM;
        }

        return ThreatLevel.LOW;
    }
}