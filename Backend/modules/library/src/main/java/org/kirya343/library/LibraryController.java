package org.kirya343.library;

import org.kirya343.library.dto.LibraryResponseDTO;
import org.kirya343.library.services.LibraryService;
import org.kirya343.security.core.annotations.controllers.Authenticated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor 
@RequestMapping("/library") 
public class LibraryController {

    private final LibraryService libraryService;

    /**
     * 
     * @param query for searching as "include:playlists,audios <any search query>"
     * @return LibraryResponseDTO, that contains audios and playlists
     */
    @GetMapping("/search")
    @Authenticated 
    public LibraryResponseDTO library(
        @RequestParam(required = false, defaultValue = "0") int page,
        @RequestParam(required = false, defaultValue = "50") int size,
        @RequestParam(required = false) String query
    ) {
        return libraryService.getLibrary(page, size, query);
    }
}
