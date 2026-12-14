package com.demo.interview.dto;

import com.demo.interview.model.IncidentEntity;
import com.demo.interview.model.NotificationEntity;

public record IncidentResponse(
        String incidentId,
        String serviceId,
        IncidentEntity.Severity severity,
        String title,
        String description,
        IncidentEntity.NotificationStatus notificationStatus,
        String createdAt,
        NotificationEntity notificationEntity
) {}
