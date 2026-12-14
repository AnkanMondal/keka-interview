package com.demo.interview.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class NotificationEntity {
    private String channel;
    private String status;
    private IncidentEntity.NotificationStatus notificationStatus;
    private String providerCallId;
    private String lastError;
}
