package org.kirya343.audio.api.service;

import java.io.IOException;

import org.kirya343.audio.api.dto.AudioChunk;

public interface Fmp4Chunker {
    
    AudioChunk getAudioChunk(long sequence) throws IOException;

    AudioChunk initializationChunk() throws IOException;

    boolean hasNext(long sequence);

    int getSequenceByPosition(double positionSeconds);

    int getChunkCount();
}
