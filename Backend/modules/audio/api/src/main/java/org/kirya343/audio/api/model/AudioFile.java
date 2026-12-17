package org.kirya343.audio.api.model;

public interface AudioFile {

    Long getId();

    String getName();

    String getPath();

    String getFormat();

    String getTitle();

    String getArtist();

    String getAlbum();

    Long getDuration();

    String getCoverUrl();

    Integer getChunks();

    Long getOwnerId();

    void setTitle(String title);

    void setArtist(String artist);

    void setAlbum(String album);

    void setDuration(Long duration);

    void setCoverUrl(String coverUrl);
}