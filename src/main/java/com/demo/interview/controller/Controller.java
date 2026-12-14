package com.demo.interview.controller;

import com.demo.interview.client.ExotelClient;
import com.demo.interview.dto.ExotelCallRequest;
import com.demo.interview.dto.ExotelCallResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/v1/items")
@RequiredArgsConstructor
public class Controller {

    private final ExotelClient exotelClient;

    @PostMapping
    public ResponseEntity<ExotelCallResponse> create(@Valid @RequestBody ExotelCallRequest request) {
        log.info("Received POST /api/v1/items name='{}'", request.name());

        Integer externalId = null;
        if (Boolean.TRUE.equals(request.callExternal())) {
            var external = exotelClient.sendPost(request.name(), request.description());
            externalId = external != null ? external.id() : null;
        }

        ExotelCallResponse exotelCallResponse = new ExotelCallResponse(
                UUID.randomUUID().toString(),
                request.name().trim(),
                request.description(),
                externalId,
                Instant.now()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(exotelCallResponse);
    }
}