package org.kirya343.audio.api;

import java.util.List;

import org.kirya343.audio.api.dto.AudioDTO;
import org.kirya343.audio.api.dto.AudiosRequest;
import org.kirya343.audio.api.model.AudioFile;
import org.kirya343.audio.api.service.Fmp4Chunker;
import org.springframework.data.domain.Page;

public interface AudioApi {

    Page<AudioDTO> getAudiosPage(AudiosRequest request);

    Fmp4Chunker createChunker(AudioFile audioFile);

    AudioFile getAudioByQueueItem(Long entryId);

    List<AudioDTO> getAudiosByIds(List<Long> ids);
}