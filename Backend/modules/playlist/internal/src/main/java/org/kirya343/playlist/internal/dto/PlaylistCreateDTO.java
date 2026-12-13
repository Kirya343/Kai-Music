package org.kirya343.playlist.internal.dto;

import java.util.List;

import org.kirya343.playlist.internal.dto.queue.QueueItemCreateDTO;

public record PlaylistCreateDTO(
    String title,
    List<QueueItemCreateDTO> audios
) {
}
