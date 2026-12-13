package org.kirya343.playlist.api.dto;

import java.util.List;

import org.kirya343.playlist.api.model.Playlist;
import org.kirya343.playlist.api.dto.queue.QueueItemDTO;
import org.kirya343.playlist.api.enums.PlaylistType;
import org.kirya343.user.api.dto.PublicUserDTO;

public record PlaylistDTO(
    Long id,
    PublicUserDTO owner,
    Long sourcePlaylistId,
    int saved,
    Long position,
    boolean isPublic,
    PlaylistType type,
    String title,
    List<QueueItemDTO> queue
) {

    public static PlaylistDTO ofPlaylist(Playlist playlist, PublicUserDTO owner, List<QueueItemDTO> queue) {

        return new PlaylistDTO(
            playlist.getId(),
            owner,
            playlist.getSourcePlaylistId(),
            playlist.getSavedBy().size(),
            playlist.getPosition(),
            playlist.isPublic(),
            playlist.getType(),
            playlist.getTitle(),
            queue
        );
    }
    
    public static PlaylistDTO ofPlaylist(Playlist playlist, PublicUserDTO owner) {
        return PlaylistDTO.ofPlaylist(playlist, owner, QueueItemDTO.ofList(playlist.getQueue()));
    }

    public static PlaylistDTO ofPlaylist(Playlist playlist) {
        // TODO: Resolve problem about fetching user
        return PlaylistDTO.ofPlaylist(playlist, null, QueueItemDTO.ofList(playlist.getQueue()));
    }

    public static PlaylistDTO ofPlaylistShort(Playlist playlist) {
        return PlaylistDTO.ofPlaylist(playlist, null, null);
    }

    public static List<PlaylistDTO> ofListShort(List<? extends Playlist> playlists) {
        return playlists.stream().map(p -> PlaylistDTO.ofPlaylistShort(p)).toList();
    }

    public static List<PlaylistDTO> ofList(List<? extends Playlist> playlists) {
        return playlists.stream().map(p -> PlaylistDTO.ofPlaylist(p)).toList();
    }
}
