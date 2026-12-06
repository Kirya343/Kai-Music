package org.kirya343.library.services;

import java.util.List;

import org.kirya343.audio.dto.AudioDTO;
import org.kirya343.audio.services.AudioQueryService;
import org.kirya343.library.dto.LibraryQueryDTO;
import org.kirya343.library.dto.LibraryResponseDTO;
import org.kirya343.playlist.dto.PlaylistDTO;
import org.kirya343.playlist.service.PlaylistQueryService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class LibraryService {

    private final AudioQueryService audioQueryService;
    private final PlaylistQueryService playlistQueryService;
    
    /**
     * 
     * @param query contains query as "[token]:value1,value2 <query>" ex. "include:playlists,audios imagine dragons"
     * @return libraryResponseDTO by query
     */
    public LibraryResponseDTO getLibrary(int page, int size, String query) {

        LibraryQueryDTO queryDTO = parseQuery(page, size, query);

        // запрос в сервис аудио
        Page<AudioDTO> audios = audioQueryService.getAudiosPage(queryDTO.getAudiosRequest());

        // запрос в сервис плейлиста
        Page<PlaylistDTO> playlists = playlistQueryService.getPlaylistsPage(queryDTO.getPlaylistsRequest());

        return new LibraryResponseDTO(playlists, audios);
    }

    private LibraryQueryDTO parseQuery(int page, int size, String query) {
        LibraryQueryDTO queryDTO = new LibraryQueryDTO(page, size);

        if (query == null || query.isBlank()) {
            return queryDTO;
        }

        StringBuilder searchQuery = new StringBuilder();

        for (String token : query.trim().split("\\s+")) {
            if (token.startsWith("include:")) {
                String[] values = token.substring(8).split(",");
                queryDTO.setInclude(List.of(values));
                continue;
            }

            if (!searchQuery.isEmpty()) {
                searchQuery.append(" ");
            }

            searchQuery.append(token);
        }

        queryDTO.setQuery(searchQuery.toString());
        queryDTO.applyParams();

        return queryDTO;
    }
}
