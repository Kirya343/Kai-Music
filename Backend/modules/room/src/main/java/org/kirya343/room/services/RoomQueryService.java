package org.kirya343.room.services;

import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.playback.api.PlaybackApi;
import org.kirya343.room.datasource.ListeningRoom;
import org.kirya343.room.datasource.ListeningRoomRepository;
import org.kirya343.room.dto.RoomDTO;
import org.kirya343.user.api.UserApi;
import org.kirya343.user.api.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class RoomQueryService {

    private final ListeningRoomRepository listeningRoomRepository;
    private final UserApi userApi;
    private final PlaybackApi playbackApi;
    
    public RoomDTO getCurrentRoom(UserAuthData authData) {

        try {
            Long roomId = playbackApi.getRoomIdByUserId(authData.id());

            if (roomId == null) throw new IllegalStateException("User isn't on room");

            ListeningRoom room = listeningRoomRepository.findById(roomId).orElseThrow(
                () -> new IllegalStateException("Room does not exist"));

            User owner = userApi.findById(room.getOwnerId()).orElseThrow();

            return RoomDTO.ofRoom(room, owner.getSub());   
        } catch (IllegalStateException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}
