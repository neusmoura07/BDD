package test.java.bank.domain;

import main.java.bank.domain.Flight;
import org.junit.Test;
import java.time.LocalTime;
import static org.assertj.core.api.Assertions.assertThat;

public class FlightTest {

    @Test
    void shouldCalculateTheArrivalTime() {
        // Red (Vermelho): Escrevemos o teste para um método que não existe
        Flight flight = new Flight("FH-101", "SYD", "MEL", LocalTime.of(6, 15), 90);

        // Green (Verde): Chamamos o método que queremos criar
        LocalTime arrivalTime = flight.getArrivalTime();

        // Refactor (Refatorar): Verificamos o resultado
        assertThat(arrivalTime).isEqualTo(LocalTime.of(7, 45));
    }
}
