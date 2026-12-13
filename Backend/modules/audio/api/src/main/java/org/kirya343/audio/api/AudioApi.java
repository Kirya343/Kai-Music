package org.kirya343.audio.api;

import org.kirya343.audio.api.dto.AudioDTO;
import org.kirya343.audio.api.dto.AudiosRequest;
import org.springframework.data.domain.Page;

public interface AudioApi {

    Page<AudioDTO> getAudiosPage(AudiosRequest request);

}