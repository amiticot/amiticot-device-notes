package com.example.devicenotes.service;

import com.example.devicenotes.dto.CreateNoteRequest;
import com.example.devicenotes.dto.NoteResponse;
import com.example.devicenotes.entity.DeviceNote;
import com.example.devicenotes.exception.ValidationException;
import com.example.devicenotes.repository.DeviceNoteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeviceNoteService {

    private static final Logger log = LoggerFactory.getLogger(DeviceNoteService.class);

    private static final int DEFAULT_LIMIT = 20;
    private static final int MIN_LIMIT = 1;
    private static final int MAX_LIMIT = 100;
    private static final int MAX_NOTE_LENGTH = 1000;

    private final DeviceNoteRepository deviceNoteRepository;

    public DeviceNoteService(DeviceNoteRepository deviceNoteRepository) {
        this.deviceNoteRepository = deviceNoteRepository;
    }

    @Transactional
    public NoteResponse createNote(Long deviceId, String username, CreateNoteRequest request) {
        validateUsername(username);
        validateNote(request.getNote());

        DeviceNote note = new DeviceNote(deviceId, request.getNote().trim(), username);
        DeviceNote saved = deviceNoteRepository.save(note);

        log.info("Note created successfully: noteId={}, deviceId={}", saved.getId(), deviceId);

        return NoteResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<NoteResponse> getNotes(Long deviceId, Integer limitParam) {
        int limit = resolveLimit(limitParam);

        return deviceNoteRepository
                .findByDeviceIdOrderByCreatedAtDesc(deviceId, PageRequest.of(0, limit))
                .stream()
                .map(NoteResponse::from)
                .collect(Collectors.toList());
    }

    // --- Private validation helpers ---

    private void validateUsername(String username) {
        if (username == null || username.isBlank()) {
            log.warn("Validation failure: X-User header is missing or blank");
            throw new ValidationException("X-User header is required and must not be blank");
        }
        if (username.length() > 100) {
            log.warn("Validation failure: X-User header exceeds 100 characters");
            throw new ValidationException("X-User header must not exceed 100 characters");
        }
    }

    private void validateNote(String note) {
        if (note == null || note.isBlank()) {
            log.warn("Validation failure: note is blank or null");
            throw new ValidationException("Note must not be blank");
        }
        if (note.length() > MAX_NOTE_LENGTH) {
            log.warn("Validation failure: note length {} exceeds maximum {}", note.length(), MAX_NOTE_LENGTH);
            throw new ValidationException("Note must not exceed " + MAX_NOTE_LENGTH + " characters");
        }
    }

    private int resolveLimit(Integer limitParam) {
        if (limitParam == null) {
            return DEFAULT_LIMIT;
        }
        if (limitParam < MIN_LIMIT || limitParam > MAX_LIMIT) {
            log.warn("Validation failure: limit={} is out of range [{}, {}]", limitParam, MIN_LIMIT, MAX_LIMIT);
            throw new ValidationException(
                    String.format("limit must be between %d and %d", MIN_LIMIT, MAX_LIMIT));
        }
        return limitParam;
    }
}
