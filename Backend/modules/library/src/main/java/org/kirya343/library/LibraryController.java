package org.kirya343.library;

import org.kirya343.library.dto.LibraryResponseDTO;
import org.kirya343.library.services.LibraryService;
import org.kirya343.security.api.annotations.controllers.Authenticated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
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
        try {
            return libraryService.getLibrary(page, size, query);
        } catch (Exception e) {
            
            log.debug("Exception while loading library: ", e);
            throw e;
        }
    }

    @PostConstruct
    public void diagnose() throws NoSuchMethodException {
        var method = getClass().getMethod(
            "library",
            int.class,
            int.class,
            String.class
        );

        log.info(
            "LibraryController loaded from: {}",
            getClass().getProtectionDomain()
                .getCodeSource()
                .getLocation()
        );

        for (var parameter : method.getParameters()) {
            log.info(
                "Parameter: {}, namePresent: {}",
                parameter.getName(),
                parameter.isNamePresent()
            );
        }
    }
}
