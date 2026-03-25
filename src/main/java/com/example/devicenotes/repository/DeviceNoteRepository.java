package com.example.devicenotes.repository;

import com.example.devicenotes.entity.DeviceNote;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeviceNoteRepository extends JpaRepository<DeviceNote, Long> {

    /**
     * Fetch notes for a device ordered by created_at DESC.
     * Ordering and limit are handled at the DB level via Pageable — no in-memory filtering.
     */
    List<DeviceNote> findByDeviceIdOrderByCreatedAtDesc(Long deviceId, Pageable pageable);
}
