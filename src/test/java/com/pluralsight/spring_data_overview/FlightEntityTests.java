package com.pluralsight.spring_data_overview;

import com.pluralsight.spring_data_overview.entity.Flight;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.data.mongodb.core.MongoOperations;

import java.time.LocalDateTime;
import java.util.List;

@DataMongoTest
class FlightEntityTests {

  @Autowired private MongoOperations mongoTemplate;

  @AfterEach
  void tearDown() {
    mongoTemplate.dropCollection(Flight.class);
  }

  @Test
  void verifyFlightCanBeSaved() {
    final Flight flight = new Flight();
    flight.setOrigin("SFO");
    flight.setDestination("LAX");
    flight.setScheduledAt(LocalDateTime.parse("2023-09-01T12:00:00"));

    mongoTemplate.insert(flight);

    // Replaces entityManager.createQuery("SELECT f FROM Flight f", Flight.class).getResultList()
    final List<Flight> resultList = mongoTemplate.findAll(Flight.class);
    Assertions.assertThat(resultList)
        .hasSize(1)
        .first()
        .usingRecursiveComparison()
        .isEqualTo(flight);
  }
}
