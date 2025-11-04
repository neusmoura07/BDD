import java.time.LocalTime
import spock.lang.Specification
import main.java.bank.ItineraryService

class WhenCalculatingArrivalTimes extends Specification {

    def "should calculate next available train times"() {
        given:
        def itineraryService = new ItineraryService()

        when:
        def proposedTrainTimes = itineraryService.findNextDepartures("Parramatta", "Town Hall", at('8:00'))

        then:
        proposedTrainTimes == [at('8:02'), at('8:11'), at('8:14')]
    }

    private LocalTime at(String time) {
        return LocalTime.parse(time)
    }
}
