package com.example.devicenotes.dto;

import com.example.devicenotes.entity.DeviceNote;
import java.time.LocalDateTime;

public class NoteResponse {

    private Long id;
    private Long deviceId;
    private String note;
    private LocalDateTime createdAt;
    private String createdBy;

    public NoteResponse() {}

    public static NoteResponse from(DeviceNote entity) {
        NoteResponse dto = new NoteResponse();
        dto.id = entity.getId();
        dto.deviceId = entity.getDeviceId();
        dto.note = entity.getNote();
        dto.createdAt = entity.getCreatedAt();
        dto.createdBy = entity.getCreatedBy();
        return dto;
    }

    // Getters
    public Long getId() { return id; }
    public Long getDeviceId() { return deviceId; }
    public String getNote() { return note; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getCreatedBy() { return createdBy; }
}
