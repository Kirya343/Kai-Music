package org.kirya343.playback.internal.presentation.dto;

import org.kirya343.audio.internal.dto.AudioDTO;
import org.kirya343.room.dto.RoomDTO;

public record RoomPlaybackDTO(
    RoomDTO room,
    int listeners,
    AudioDTO audio
) {
}
