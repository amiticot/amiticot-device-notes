package com.example.devicenotes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateNoteRequest {

    @NotBlank(message = "Note must not be blank")
    @Size(max = 1000, message = "Note must not exceed 1000 characters")
    private String note;

    public CreateNoteRequest() {}

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
