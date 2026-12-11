package org.kirya343.room.services;

import org.kirya343.authorization.api.dto.UserAuthData;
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
    
    public RoomDTO getCurrentRoom(UserAuthData authData) {
        ListeningRoom room = listeningRoomRepository.findRoomByUserId(authData.id()).orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        User owner = userApi.findById(room.getOwnerId()).orElseThrow();

        return RoomDTO.ofRoom(room, owner.getSub());
    }
}
