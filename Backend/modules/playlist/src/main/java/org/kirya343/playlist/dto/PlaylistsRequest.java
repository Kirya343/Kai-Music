package org.kirya343.playlist.dto;

public record PlaylistsRequest(
    int page, 
    int size,
    String query
) {

    public PlaylistsRequest(String query) {
        this(0, 50, query);
    }

    public PlaylistsRequest(int page, String query) {
        this(page, 50, query);
    }
}
