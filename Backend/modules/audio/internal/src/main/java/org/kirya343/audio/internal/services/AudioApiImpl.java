package org.kirya343.audio.internal.services;

import org.kirya343.audio.api.dto.AudioDTO;
import org.kirya343.audio.api.dto.AudiosRequest;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AudioApiImpl {

    private final AudioQueryService audioQueryService;
    
    public Page<AudioDTO> getAudiosPage(AudiosRequest request) {
        return audioQueryService.getAudiosPage(request);
    }
}
