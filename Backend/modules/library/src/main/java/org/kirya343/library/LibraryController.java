package org.kirya343.library;

import org.kirya343.library.dto.LibraryResponseDTO;
import org.kirya343.security.core.annotations.controllers.Authenticated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor 
@RequestMapping("/library") 
public class LibraryController {

    @GetMapping("/search")
    @Authenticated 
    public LibraryResponseDTO library() {

        return new LibraryResponseDTO();
    }
}
