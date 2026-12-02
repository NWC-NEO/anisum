package com.github.nwcneo.anisum.library;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class MockYummyAnimeLists {

    private final Map<LibraryStatus, List<Long>> lists;

    public MockYummyAnimeLists() {
        lists = Map.of(
                LibraryStatus.WATCHING, List.of(1L, 4L),
                LibraryStatus.PLANNED, List.of(2L, 5L),
                LibraryStatus.COMPLETED, List.of(3L),
                LibraryStatus.ON_HOLD, List.of(6L)
        );
    }

    public Map<LibraryStatus, List<Long>> findAllLists() {
        return lists;
    }
}
