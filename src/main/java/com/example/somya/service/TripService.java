package com.example.somya.service;

//package com.example.tripmanagement.service;

import com.example.somya.dto.TripDTO;
import com.example.somya.entity.Trip;
import com.example.somya.entity.TripStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface TripService {

    Trip createTrip(TripDTO dto);

    Page<Trip> getAllTrips(Pageable pageable);

    Trip getTripById(Integer id);

    Trip updateTrip(Integer id, TripDTO dto);

    void deleteTrip(Integer id);

    List<Trip> searchByDestination(String destination);

    List<Trip> filterByStatus(TripStatus status);

    List<Trip> findBetweenDates(LocalDate start, LocalDate end);

    Map<String, Object> getTripSummary();
}
