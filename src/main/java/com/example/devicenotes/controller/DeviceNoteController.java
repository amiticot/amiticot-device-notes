package com.example.devicenotes.controller;

import com.example.devicenotes.dto.CreateNoteRequest;
import com.example.devicenotes.dto.NoteResponse;
import com.example.devicenotes.service.DeviceNoteService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/devices/{deviceId}/notes")
public class DeviceNoteController {

    private static final Logger log = LoggerFactory.getLogger(DeviceNoteController.class);

    private final DeviceNoteService deviceNoteService;

    public DeviceNoteController(DeviceNoteService deviceNoteService) {
        this.deviceNoteService = deviceNoteService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NoteResponse createNote(
            @PathVariable Long deviceId,
            @RequestHeader(value = "X-User", required = false) String xUser,
            @Valid @RequestBody CreateNoteRequest request) {

        log.info("POST /api/v1/devices/{}/notes - user={}", deviceId, xUser);
        return deviceNoteService.createNote(deviceId, xUser, request);
    }

    @GetMapping
    public List<NoteResponse> getNotes(
            @PathVariable Long deviceId,
            @RequestParam(required = false) Integer limit) {

        log.info("GET /api/v1/devices/{}/notes - limit={}", deviceId, limit);
        return deviceNoteService.getNotes(deviceId, limit);
    }
}
