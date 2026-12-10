package org.kirya343.room.services;

import org.kirya343.room.datasource.ListeningRoom;
import org.kirya343.user.internal.datasource.UserModel;
import org.kirya343.security.api.dto.UserAuthData;
import org.kirya343.room.datasource.ListeningRoomRepository;
import org.kirya343.common.event.room.RoomDeletedEvent;
import org.kirya343.common.event.room.RoomDisconnectedEvent;
import org.kirya343.room.dto.PlaybackSubscribeEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service 
@Slf4j 
@RequiredArgsConstructor 
public class RoomCommandService {

    private final ListeningRoomRepository listeningRoomRepository;
    private final EntityManager entityManager;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional 
    public ListeningRoom createRoom(UserAuthData authData) {
        return createRoom(authData, null);
    }
    
    @Transactional 
    public ListeningRoom createRoom(UserAuthData authData, String vibe) {
        listeningRoomRepository.findAllByOwnerId(authData.id())
            .forEach(r -> deleteRoom(r));

        ListeningRoom room = new ListeningRoom(
            entityManager.getReference(UserModel.class, authData.id())
        );

        ListeningRoom saved = listeningRoomRepository.save(room);

        eventPublisher.publishEvent(new PlaybackSubscribeEvent(authData, "ROOM", room.getId()));

        if (vibe != null && vibe.equals("RUNDOM")) {
            // TODO написать логику согздания плейлиста с рандомными аудио
        }

        return saved;
    }

    @Transactional
    public void deleteRoom(ListeningRoom room) {
        eventPublisher.publishEvent(new RoomDeletedEvent(room.getId()));

        listeningRoomRepository.delete(room);
    }

    public void joinRoom(String code, UserAuthData authData) {
        ListeningRoom prevRoom = listeningRoomRepository.findRoomByUserId(authData.id()).orElse(null);

        if (prevRoom != null) {
            eventPublisher.publishEvent(new RoomDisconnectedEvent(authData.sub(), prevRoom.getId()));
        }

        ListeningRoom newRoom = listeningRoomRepository.findByCode(code).orElseThrow();

        eventPublisher.publishEvent(new PlaybackSubscribeEvent(authData, "ROOM", newRoom.getId()));
    }
}
