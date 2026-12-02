package com.github.nwcneo.anisum.api;

import com.github.nwcneo.anisum.api.dto.LibraryAnimeDto;
import com.github.nwcneo.anisum.library.LibraryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping
    public List<LibraryAnimeDto> getLibrary() {
        return libraryService.findAll();
    }
}
