package org.kirya343.library.dto;

import org.kirya343.audio.api.dto.AudioDTO;
import org.kirya343.playlist.api.dto.PlaylistDTO;
import org.springframework.data.domain.Page;

public record LibraryResponseDTO(
    Page<PlaylistDTO> playlists,
    Page<AudioDTO> audios
) {
}
