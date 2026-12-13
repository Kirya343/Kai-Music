package org.kirya343.audio.internal.services;

import java.util.List;

import org.kirya343.audio.internal.datasource.AudioFileModel;
import org.kirya343.audio.internal.datasource.AudioFileRepository;
import org.kirya343.audio.internal.datasource.AudioFileSpecification;
import org.kirya343.playlist.api.PlaylistApi;
import org.kirya343.audio.api.dto.AudioDTO;
import org.kirya343.audio.api.dto.AudiosRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AudioQueryService {

    private final AudioFileRepository audioFileRepository;
    private final PlaylistApi playlistApi;

    public List<AudioDTO> getUserLibrary(Long userId) {
        List<AudioFileModel> audios = audioFileRepository.findByOwnerId(userId);
        return AudioDTO.ofList(audios);
    }

    public Page<AudioDTO> getAudiosPage(AudiosRequest request) {
        if (request == null) return null;

        Page<AudioFileModel> result = audioFileRepository.findAll(
            AudioFileSpecification.search(request.query()),
            PageRequest.of(
                request.page(), 
                request.size(), 
                Sort.by("title").ascending()
            )
        );

        return result.map(a -> AudioDTO.ofAudioFile(a));
    }

    public AudioFileModel getAudioByQueueItem(Long entryId) {

        Long audioId = playlistApi.getAudioIdByQueueItem(entryId);

        AudioFileModel audioFile = audioFileRepository.findById(audioId).orElse(null);

        return audioFile;
    }
}
