package org.kirya343.playlist.dto.queue;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

import org.kirya343.audio.dto.AudioDTO;
import org.kirya343.playlist.datasource.model.QueueItem;

public record QueueItemDTO(
    Long id,
    Long position,
    AudioDTO audio
) implements IQueueItem {

    public static QueueItemDTO ofQueueItem(QueueItem qi) {
        return new QueueItemDTO(
            qi.getId(),
            qi.getPosition(),
            AudioDTO.ofAudioFile(qi.getAudio())
        );
    }

    public static QueueItemDTO ofPlaylistItem(IPlaylistQueueItem queueItem) {
        return new QueueItemDTO(
            queueItem.id(),
            queueItem.position(),
            null
        );
    }

    public static List<QueueItemDTO> ofList(Collection<QueueItem> queueItems) {
        return queueItems.stream().map(QueueItemDTO::ofQueueItem).toList();
    }

    public static List<QueueItemDTO> ofListForPlaylist(
        Long playlistId,
        Collection<? extends IPlaylistQueueItem> queueItems
    ) {
        return queueItems.stream()
            .filter(qi -> Objects.equals(qi.playlistId(), playlistId))
            .map(QueueItemDTO::ofPlaylistItem)
            .toList();
    }
}
