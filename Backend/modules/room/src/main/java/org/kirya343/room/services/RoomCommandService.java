package org.kirya343.room.services;

import org.kirya343.room.datasource.ListeningRoom;
import org.kirya343.room.datasource.ListeningRoomRepository;
import org.kirya343.authorization.api.dto.UserAuthData;
import org.kirya343.common.event.room.RoomDeletedEvent;
import org.kirya343.common.event.room.RoomDisconnectedEvent;
import org.kirya343.playback.api.PlaybackApi;
import org.kirya343.room.dto.PlaybackSubscribeEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service 
@Slf4j 
@RequiredArgsConstructor 
public class RoomCommandService {

    private final ListeningRoomRepository listeningRoomRepository;
    private final ApplicationEventPublisher eventPublisher;
    private final PlaybackApi playbackApi;

    @Transactional 
    public ListeningRoom createRoom(UserAuthData authData) {
        return createRoom(authData, null);
    }
    
    @Transactional 
    public ListeningRoom createRoom(UserAuthData authData, String vibe) {
        listeningRoomRepository.findAllByOwnerId(authData.id())
            .forEach(this::deleteRoom);

        ListeningRoom room = listeningRoomRepository.save(new ListeningRoom(authData));

        eventPublisher.publishEvent(new PlaybackSubscribeEvent(authData, "ROOM", room.getId()));

        if (vibe != null && vibe.equals("RUNDOM")) {
            // TODO написать логику согздания плейлиста с рандомными аудио
        }

        return room;
    }

    @Transactional
    public void deleteRoom(ListeningRoom room) {
        eventPublisher.publishEvent(new RoomDeletedEvent(room.getId()));

        listeningRoomRepository.delete(room);
    }

    public void joinRoom(String code, UserAuthData authData) {
        Long prevRoomId = playbackApi.getRoomIdByUserId(authData.id());

        if (prevRoomId != null) {
            eventPublisher.publishEvent(new RoomDisconnectedEvent(authData.sub(), prevRoomId));
        }

        ListeningRoom newRoom = listeningRoomRepository.findByCode(code).orElseThrow();

        eventPublisher.publishEvent(new PlaybackSubscribeEvent(authData, "ROOM", newRoom.getId()));
    }
}
