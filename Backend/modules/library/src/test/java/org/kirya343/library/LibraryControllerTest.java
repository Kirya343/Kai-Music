package org.kirya343.library;

import org.kirya343.library.services.LibraryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

@ExtendWith(MockitoExtension.class)
class LibraryControllerTest {

    @Mock
    private LibraryService libraryService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = standaloneSetup(
            new LibraryController(libraryService)
        ).build();
    }

    @Test
    void shouldResolveRequestParameters() throws Exception {
        when(libraryService.getLibrary(0, 50, null))
            .thenReturn(null);

        mockMvc.perform(get("/library/search"))
            .andExpect(status().isOk());

        verify(libraryService).getLibrary(0, 50, null);
    }

    @Test
    void shouldResolveCustomRequestParameters() throws Exception {
        when(libraryService.getLibrary(2, 20, "test"))
            .thenReturn(null);

        mockMvc.perform(
            get("/library/search")
                .param("page", "2")
                .param("size", "20")
                .param("query", "test")
        ).andExpect(status().isOk());

        verify(libraryService).getLibrary(2, 20, "test");
    }
}