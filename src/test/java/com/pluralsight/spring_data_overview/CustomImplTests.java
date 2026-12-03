package com.pluralsight.spring_data_overview;

import com.pluralsight.spring_data_overview.entity.Flight;
import com.pluralsight.spring_data_overview.repository.FlightRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class CustomImplTests {

  @Autowired private FlightRepository flightRepository;

  @Test
  void shouldSaveCustomImpl() {
    final Flight toDelete = createFlight("London");
    final Flight toKeep = createFlight("Paris");
    flightRepository.save(toDelete);
    flightRepository.save(toKeep);

    flightRepository.deleteByOrigin("London");

    assertThat(flightRepository.findAll())
        .hasSize(1)
        .first()
        .usingRecursiveComparison()
        .isEqualTo(toKeep);
  }

  private Flight createFlight(String origin) {
    final Flight flight = new Flight();
    flight.setOrigin(origin);
    flight.setDestination("Tokyo");
    return flight;
  }
}
