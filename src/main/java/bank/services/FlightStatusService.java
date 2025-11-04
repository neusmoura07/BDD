package main.java.bank.services;
import main.java.bank.domain.Flight;
import main.java.bank.domain.FlightSearch;
import main.java.bank.domain.FlightStatus;

import java.util.List;

public class FlightStatusService {
    // (O compilador precisa que este método exista)
    public StatusUpdater updateStatusForFlight(String flightId) {
        // Retorna um objeto "falso" para o código compilar
        return new StatusUpdater();
    }

    // (Classe interna "falsa" para o método .to() funcionar)
    public class StatusUpdater {
        public void to(FlightStatus status) {

        }
    }

    public List<Flight> findFlightsByDepartureCity(FlightSearch searchCriteria) {

        return null;
    }

}