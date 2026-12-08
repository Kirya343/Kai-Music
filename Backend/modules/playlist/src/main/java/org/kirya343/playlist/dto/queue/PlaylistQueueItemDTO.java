package org.kirya343.playlist.dto.queue;

public record PlaylistQueueItemDTO(
    Long id,
    Long position,
    Long playlistId
) implements IPlaylistQueueItem {
}