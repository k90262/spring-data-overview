package com.pluralsight.spring_data_overview.service;

import com.pluralsight.spring_data_overview.entity.Flight;
import com.pluralsight.spring_data_overview.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class FlightService {
  private FlightRepository flightRepository;

  @Autowired
  public FlightService(FlightRepository flightRepository) {
    this.flightRepository = flightRepository;
  }

  public void saveFlight(Flight flight) {
    flightRepository.save(flight);
    throw new RuntimeException("I failed");
  }

  @Transactional
  public void saveFlightTransactional(Flight flight) {
    flightRepository.save(flight);
    throw new RuntimeException("I failed");
  }
}
