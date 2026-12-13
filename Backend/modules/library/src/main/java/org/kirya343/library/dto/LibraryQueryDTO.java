package org.kirya343.library.dto;

import java.util.List;

import org.kirya343.audio.api.dto.AudiosRequest;
import org.kirya343.playlist.api.dto.PlaylistsRequest;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Slf4j 
public class LibraryQueryDTO {

    public LibraryQueryDTO(int page, int size) {
        this.page = page;
        this.size = Math.clamp(size, 5, 100);

        log.debug("built LibraryQueryDTO with page: {} and size: {}", this.page, this.size);
    }

    private int page;
    private int size;

    @Setter 
    private List<String> include;
    @Setter 
    private String query;

    @Getter 
    private AudiosRequest audiosRequest = null;
    @Getter 
    private PlaylistsRequest playlistsRequest = null;

    public void applyParams() {
        if (include != null) {
            if (include.contains("audios")) {
                buildAudiosRequest(false);
            }
            if (include.contains("playlists")) {
                buildPlaylistRequest(false);
            }
        } else {
            buildPlaylistRequest(true);
            buildAudiosRequest(true);
        }
    }

    private void buildPlaylistRequest(boolean noPage) {
        if (noPage) {
            playlistsRequest = PlaylistsRequest.noPage(size, query);
        } else {
            playlistsRequest = new PlaylistsRequest(page, size, query);
        }
    }

    private void buildAudiosRequest(boolean noPage) {
        if (noPage) {
            audiosRequest = AudiosRequest.noPage(size, query);
        } else {
            audiosRequest = new AudiosRequest(page, size, query);
        }
    }
}
