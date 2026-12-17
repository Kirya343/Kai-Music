package org.kirya343.audio.api.dto;

public record AudiosRequest(
    int page, 
    int size,
    String query
) {
    public static AudiosRequest noPage(int size, String query) {
        return new AudiosRequest(0, size, query);
    }
}
