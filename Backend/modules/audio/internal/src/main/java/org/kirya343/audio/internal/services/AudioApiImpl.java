package org.kirya343.audio.internal.services;

import java.util.List;
import java.util.Optional;

import org.kirya343.audio.api.AudioApi;
import org.kirya343.audio.api.dto.AudioDTO;
import org.kirya343.audio.api.dto.AudiosRequest;
import org.kirya343.audio.api.model.AudioFile;
import org.kirya343.audio.api.service.Fmp4Chunker;
import org.kirya343.audio.internal.datasource.AudioFileModel;
import org.kirya343.audio.internal.datasource.AudioFileRepository;
import org.kirya343.audio.internal.services.storage.AudioStorageService;
import org.kirya343.audio.internal.services.util.Fmp4ChunkerImpl;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AudioApiImpl implements AudioApi {

    private final AudioQueryService audioQueryService;
    private final AudioStorageService audioStorageService;
    private final AudioFileRepository audioFileRepository;
    
    public Page<AudioDTO> getAudiosPage(AudiosRequest request) {
        return audioQueryService.getAudiosPage(request);
    }
    
    public Fmp4Chunker createChunker(AudioFile audioFile) {
        return new Fmp4ChunkerImpl(
            audioStorageService, 
            audioFile.getPath(), 
            audioFile.getChunks()
        );
    }

    public Optional<? extends AudioFile> findById(Long entryId) {
        return audioFileRepository.findById(entryId);
    }

    public List<AudioDTO> getAudiosByIds(List<Long> ids) {

        List<AudioFileModel> audioFiles = audioFileRepository.findAllById(ids);
        
        return AudioDTO.ofList(audioFiles);
    }
}
