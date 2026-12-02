package com.github.nwcneo.anisum.api.dto;

import com.github.nwcneo.anisum.library.LibraryStatus;

public record LibraryAnimeDto(
        Long id,
        String title,
        Integer releaseYear,
        Integer totalEpisodes,
        String description,
        LibraryStatus status
) {
}
