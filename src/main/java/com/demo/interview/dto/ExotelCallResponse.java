package com.demo.interview.dto;

import com.demo.interview.model.IncidentEntity;

public record ExotelCallResponse(
        String callSid,
        String status
) {
    public static ExotelCallResponse from(IncidentEntity ie) {
        return new ExotelCallResponse(
                ie.getServiceId(),
                ie.getSeverity().name()
        );
    }
}