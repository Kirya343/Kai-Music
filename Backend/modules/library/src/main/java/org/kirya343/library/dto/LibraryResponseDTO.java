package org.kirya343.library.dto;

import java.util.List;

import org.kirya343.audio.dto.AudioDTO;
import org.kirya343.playlist.dto.PlaylistDTO;

public record LibraryResponseDTO(
    List<PlaylistDTO> playlists,
    List<AudioDTO> audios
) {
}
