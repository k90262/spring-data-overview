package com.pluralsight.spring_data_overview;

import com.pluralsight.spring_data_overview.entity.Flight;
import com.pluralsight.spring_data_overview.repository.FlightRepository;
import com.pluralsight.spring_data_overview.service.FlightService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class TransactionalTests {

  @Autowired private FlightRepository flightRepository;

  @Autowired private FlightService flightService;

  @BeforeEach
  public void setUp() {
    flightRepository.deleteAll();
  }

  @Test
  void shouldNotRollBackWhenTheresNoTransaction() {
    try {
      flightService.saveFlight(new Flight());
    } catch (Exception e) {
      // Do nothing
    } finally {
      assertThat(flightRepository.findAll()).isNotEmpty();
    }
  }

  @Test
  void shouldRollBackWhenThereIsATransaction() {
    try {
      flightService.saveFlightTransactional(new Flight());
    } catch (Exception e) {
      // Do nothing
    } finally {
      assertThat(flightRepository.findAll()).isEmpty();
    }
  }
}
