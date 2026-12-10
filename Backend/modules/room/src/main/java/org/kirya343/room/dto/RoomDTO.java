package org.kirya343.room.dto;

import org.kirya343.room.datasource.ListeningRoom;
import org.kirya343.user.api.dto.ShortUserDTO;

import java.util.List;

import org.kirya343.audio.datasource.AudioFile;


public record RoomDTO(
    Long id,
    String title,
    String ownerSub,
    String code
) {
    public static RoomDTO ofRoom(ListeningRoom room, AudioFile audio) {
        return new RoomDTO(
            room.getId(),
            room.getTitle() != null ? room.getTitle() : room.getOwner().getName() + "\'s room",
            room.getOwner().getSub(),
            room.getCode()
        );
    }

    public static RoomDTO ofRoom(ListeningRoom room) {

        return new RoomDTO(
            room.getId(),
            room.getTitle() != null ? room.getTitle() : room.getOwner().getName() + "\'s room",
            room.getOwner().getSub(),
            room.getCode()
        );
    }

    public static RoomDTO updateMembers(RoomDTO room, List<ShortUserDTO> listeners) {
        return new RoomDTO(
            room.id(), 
            room.title(), 
            room.ownerSub(),
            room.code()
        );
    }
}