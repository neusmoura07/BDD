package main.java.bank.controller;

import main.java.bank.domain.Flight;
import main.java.bank.domain.FlightSearch;
import main.java.bank.services.FlightStatusService;
import java.util.List;

public class FlightStatusController {

    // O @InjectMocks vai injetar o Mock do Service aqui
    private FlightStatusService flightStatusService;

    public List<Flight> findFlights(FlightSearch searchCriteria) {
        return flightStatusService.findFlightsByDepartureCity(searchCriteria);
    }
}
