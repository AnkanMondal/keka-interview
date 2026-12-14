package com.demo.interview.service;

import com.demo.interview.client.ExotelClient;
import com.demo.interview.dto.AlertRequest;
import com.demo.interview.dto.IncidentResponse;
import com.demo.interview.model.IncidentEntity;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IncidentService {
    private final IncidentResponse incidentResponse;
    private final ExotelClient exotelClient;

    @Value("${app.exotel.default-oncall-number}")
    private String defaultOnCallNumber;

    public IncidentResponse ingestAlert(AlertRequest alertRequest) {
        String incidentId = UUID.randomUUID().toString();
        IncidentEntity.NotificationStatus initiateNotificationStatus = switch (alertRequest.severity()) {
            case INFO -> "NOT REQUIRED";
            case WARNING -> "SKIPPED";
            case CRITICAL -> "NOT REQUIRED";
        }
    }
}
