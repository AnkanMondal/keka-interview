package com.demo.interview.dto;

import com.demo.interview.model.IncidentEntity;

public record AlertRequest(
        String serviceId,
        IncidentEntity.Severity severity,
        String title,
        String description,
        String dedupKey,
        String timestamp
) {}