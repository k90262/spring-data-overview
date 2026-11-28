package com.pluralsight.spring_data_overview;

import com.pluralsight.spring_data_overview.entity.Flight;
import com.pluralsight.spring_data_overview.repository.FlightRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Sort;

import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class PagingAndSortingTests {

  @Autowired private FlightRepository flightRepository;

  @BeforeEach
  public void setup() {
    flightRepository.deleteAll();
  }

  @Test
  void shouldSortFlightsByDestination() {
    final Flight mardrid = createFlight("Mardrid");
    final Flight london = createFlight("London");
    final Flight paris = createFlight("Paris");
    flightRepository.saveAll(List.of(mardrid, london, paris));

    final Iterable<Flight> flights = flightRepository.findAll(Sort.by("destination"));

    assertThat(flights).hasSize(3);
    final Iterator<Flight> iterator = flights.iterator();
    assertThat(iterator.next().getDestination()).isEqualTo("London");
    assertThat(iterator.next().getDestination()).isEqualTo("Mardrid");
    assertThat(iterator.next().getDestination()).isEqualTo("Paris");
  }

  @Test
  void shouldSortFlightsByDestinationAndThenScheduled() {
    final LocalDateTime now = LocalDateTime.now();
    final Flight paris1 = createFlight("Paris", now);
    final Flight paris2 = createFlight("Paris", now.plusHours(2));
    final Flight paris3 = createFlight("Paris", now.minusHours(1));
    final Flight london1 = createFlight("London", now.plusHours(1));
    final Flight london2 = createFlight("London", now);
    flightRepository.saveAll(List.of(paris1, paris2, paris3, london1, london2));

    final Iterable<Flight> flights = flightRepository.findAll(Sort.by("destination", "scheduledAt"));

    assertThat(flights).hasSize(5);
    final Iterator<Flight> iterator = flights.iterator();
    assertThat(iterator.next()).usingRecursiveComparison().isEqualTo(london2);
    assertThat(iterator.next()).usingRecursiveComparison().isEqualTo(london1);
    assertThat(iterator.next()).usingRecursiveComparison().isEqualTo(paris3);
    assertThat(iterator.next()).usingRecursiveComparison().isEqualTo(paris1);
    assertThat(iterator.next()).usingRecursiveComparison().isEqualTo(paris2);
  }

  private Flight createFlight(String destination, LocalDateTime now) {
    Flight flight = new Flight();
    flight.setDestination(destination);
    flight.setOrigin("London");
    flight.setScheduledAt(now);
    return flight;
  }

  private Flight createFlight(String destination) {
    return createFlight(destination, LocalDateTime.parse("2023-01-01T12:00:00"));
  }
}
