package org.kirya343.playlist.api.dto.queue;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.kirya343.audio.api.dto.AudioDTO;
import org.kirya343.playlist.api.model.QueueItem;

public record QueueItemDTO(
    Long id,
    Long position,
    AudioDTO audio
) implements IQueueItem {

    public static QueueItemDTO ofModel(QueueItem qi, AudioDTO audio) {
        return new QueueItemDTO(
            qi.getId(),
            qi.getPosition(),
            audio
        );
    }

    public static QueueItemDTO ofPlaylistItem(IPlaylistQueueItem queueItem) {
        return new QueueItemDTO(
            queueItem.id(),
            queueItem.position(),
            null
        );
    }

    public static List<QueueItemDTO> ofList(
        Collection<? extends QueueItem> queueItems, 
        Collection<AudioDTO> audios
    ) {

        Map<Long, AudioDTO> audioMap = audios.stream()
            .collect(Collectors.toMap(
                AudioDTO::id,
                Function.identity()
            ));

        return queueItems.stream()
            .map(qi -> QueueItemDTO.ofModel(
                qi,
                audioMap.get(qi.getAudioId())
            ))
            .toList();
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
