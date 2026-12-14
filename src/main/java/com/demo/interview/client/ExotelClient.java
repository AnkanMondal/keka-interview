package com.demo.interview.client;

import com.demo.interview.dto.ExotelCallRequest;
import com.demo.interview.dto.ExotelCallResponse;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class ExotelClient {

    private final RestClient externalRestClient;

    @Value("${app.exotel.from-number}")
    private String fromNumber;

    public ExotelCallResponse triggerOnCallAlert(String toNumber, String alertMessage) {
        ExotelCallRequest payload = new ExotelCallRequest(
                toNumber,
                alertMessage
        );
        log.debug("Calling triggerOnCallAlert method");
        try {
            ExotelCallResponse exotelCallResponse = externalRestClient.post()
                    .uri("/v1/calls")
                    .body(payload)
                    .retrieve()
                    .body(ExotelCallResponse.class);
            log.info("Exotel call triggered with message={}", alertMessage);
            return exotelCallResponse;
        } catch (RestClientException restClientException) {
            throw new RestClientException("Endpoint unreachable");
        }
    }
}