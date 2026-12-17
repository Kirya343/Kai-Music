package org.kirya343.room.dto;

import org.kirya343.room.datasource.ListeningRoom;
import org.kirya343.user.api.dto.PublicUserDTO;

import java.util.List;

public record RoomDTO(
    Long id,
    String title,
    String ownerSub,
    String code
) {
    public static RoomDTO ofRoom(ListeningRoom room, String ownerSub) {
        return new RoomDTO(
            room.getId(),
            room.getTitle(),
            ownerSub,
            room.getCode()
        );
    }

    public static RoomDTO updateMembers(RoomDTO room, List<PublicUserDTO> listeners) {
        return new RoomDTO(
            room.id(), 
            room.title(), 
            room.ownerSub(),
            room.code()
        );
    }
}