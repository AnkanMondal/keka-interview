package com.demo.interview.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class IncidentEntity {
    private String incidentId;
    private String serviceId;
    private Severity severity;

    public enum Severity {
        CRITICAL,
        INFO,
        WARNING;

        @JsonCreator
        public static Severity from(String value) {
            if (null == value || value.isBlank()) {
                return null;
            }
            return Severity.valueOf(value.trim().toUpperCase());
        }
    }

    public enum IncidentStatus {
        TRIGGERED,
        NOTIFIED,
        RESOLVED;

        @JsonCreator
        public static IncidentStatus from(String value) {
            if (null == value || value.isBlank()) {
                return null;
            }
            return IncidentStatus.valueOf(value.trim().toUpperCase());
        }
    }

    public enum NotificationStatus {
        SENT,
        FAILED,
        SKIPPED;

        @JsonCreator
        public static NotificationStatus from(String value) {
            if (null == value || value.isBlank()) {
                return null;
            }
            return NotificationStatus.valueOf(value.trim().toUpperCase());
        }
    }
}
