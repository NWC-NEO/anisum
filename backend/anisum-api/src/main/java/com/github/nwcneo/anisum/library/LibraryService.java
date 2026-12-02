package com.github.nwcneo.anisum.library;

import com.github.nwcneo.anisum.api.dto.AnimeDto;
import com.github.nwcneo.anisum.api.dto.LibraryAnimeDto;
import com.github.nwcneo.anisum.catalog.MockAnimeCatalog;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class LibraryService {

    private final MockYummyAnimeLists yummyAnimeLists;
    private final MockAnimeCatalog animeCatalog;

    public LibraryService(MockYummyAnimeLists yummyAnimeLists, MockAnimeCatalog animeCatalog) {
        this.yummyAnimeLists = yummyAnimeLists;
        this.animeCatalog = animeCatalog;
    }

    public List<LibraryAnimeDto> findAll() {
        Map<LibraryStatus, List<Long>> lists = yummyAnimeLists.findAllLists();
        Map<Long, LibraryStatus> statusByAnimeId = new HashMap<>();
        List<LibraryAnimeDto> library = new ArrayList<>();

        for (LibraryStatus status : LibraryStatus.values()) {
            for (Long animeId : lists.getOrDefault(status, List.of())) {
                LibraryStatus previousStatus = statusByAnimeId.putIfAbsent(animeId, status);
                if (previousStatus != null) {
                    throw new IllegalStateException(
                            "Duplicate anime ID " + animeId + " in lists " + previousStatus + " and " + status
                    );
                }

                AnimeDto anime = animeCatalog.findById(animeId).orElseThrow(() ->
                        new IllegalStateException("Unknown anime ID " + animeId + " in list " + status)
                );
                library.add(new LibraryAnimeDto(
                        anime.id(), anime.title(), anime.releaseYear(), anime.totalEpisodes(),
                        anime.description(), status
                ));
            }
        }

        return List.copyOf(library);
    }
}
