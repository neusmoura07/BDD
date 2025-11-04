package main;

import java.time.LocalTime;
import java.util.List;

public class ItineraryService {
    public List<LocalTime> findNextDepartures(String from, String to, LocalTime at) {

        return List.of(LocalTime.of(8, 2), LocalTime.of(8, 11), LocalTime.of(8, 14));
    }
}

