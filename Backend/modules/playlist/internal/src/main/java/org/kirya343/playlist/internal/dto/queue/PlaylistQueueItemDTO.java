package org.kirya343.playlist.internal.dto.queue;

import org.kirya343.playlist.api.dto.queue.IPlaylistQueueItem;

public record PlaylistQueueItemDTO(
    Long id,
    Long position,
    Long playlistId
) implements IPlaylistQueueItem {
}