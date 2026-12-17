package org.kirya343.playlist.api.dto;

public record PlaylistsRequest(
    int page, 
    int size,
    String query
) {

    public static PlaylistsRequest noPage(int size, String query) {
        return new PlaylistsRequest(0, size, query);
    }
}
