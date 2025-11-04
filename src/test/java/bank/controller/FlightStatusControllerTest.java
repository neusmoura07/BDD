package test.java.bank.controller;

import main.java.bank.controller.FlightStatusController;
import main.java.bank.domain.Flight;
import main.java.bank.domain.FlightSearch;
import main.java.bank.services.FlightStatusService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;


public class FlightStatusControllerTest {

    @Mock
    FlightStatusService flightStatusService; // O Mock (Dublê Falso)

    @InjectMocks
    FlightStatusController controller; // A classe real que estamos testando

    @BeforeEach
    public void initMocks() {
        // Inicializa os campos marcados com @Mock e @InjectMocks
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void shouldReturnFlightsFromASpecifiedDepartureCity() {
        // 1. Preparação (Arrange/Given)
        FlightSearch searchCriteria = new FlightSearch("SYD", "MEL");
        Flight foundFlight = new Flight("FH-101", "SYD", "MEL");

        // "Quando o service falso for chamado com 'searchCriteria',
        // então retorne a lista 'foundFlight'"
        when(flightStatusService.findFlightsByDepartureCity(searchCriteria))
                .thenReturn(Collections.singletonList(foundFlight));

        // 2. Ação (Act/When)
        // Chamamos o método real do Controller
        List<Flight> results = controller.findFlights(searchCriteria);

        // 3. Verificação (Assert/Then)
        assertThat(results).contains(foundFlight);
    }
}