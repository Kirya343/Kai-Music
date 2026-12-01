package org.kirya343.audio.dto;

public record AudiosRequest(
    int page, 
    int size,
    String query
) {
    public AudiosRequest(String query) {
        this(0, 50, query);
    }

    public AudiosRequest(int page, String query) {
        this(page, 50, query);
    }
}
