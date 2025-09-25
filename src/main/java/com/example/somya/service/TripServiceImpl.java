package com.example.somya.service;

//package com.example.tripmanagement.service.impl;

import com.example.somya.dto.TripDTO;
import com.example.somya.entity.Trip;
import com.example.somya.entity.TripStatus;
//import com.example.somya.exception.ResourceNotFoundException;
import com.example.somya.exception.ResourceNotFoundException;
import com.example.somya.repository.TripRepository;
import com.example.somya.service.TripService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TripServiceImpl implements TripService {

    @Autowired
    private TripRepository tripRepository;

    @Override
    public Trip createTrip(TripDTO dto) {
        Trip trip = new Trip();
        trip.setDestination(dto.getDestination());
        trip.setStartDate(dto.getStartDate());
        trip.setEndDate(dto.getEndDate());
        trip.setPrice(dto.getPrice());
        trip.setStatus(dto.getStatus());
        return tripRepository.save(trip);
    }

    @Override
    public Page<Trip> getAllTrips(Pageable pageable) {
        return tripRepository.findAll(pageable);
    }

    @Override
    public Trip getTripById(Integer id) {
        return tripRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trip not found with id: " + id));
    }

    @Override
    public Trip updateTrip(Integer id, TripDTO dto) {
        Trip trip = getTripById(id);
        trip.setDestination(dto.getDestination());
        trip.setStartDate(dto.getStartDate());
        trip.setEndDate(dto.getEndDate());
        trip.setPrice(dto.getPrice());
        trip.setStatus(dto.getStatus());
        return tripRepository.save(trip);
    }

    @Override
    public void deleteTrip(Integer id) {
        Trip trip = getTripById(id);
        tripRepository.delete(trip);
    }

    @Override
    public List<Trip> searchByDestination(String destination) {
        return tripRepository.findByDestinationContainingIgnoreCase(destination);
    }

    @Override
    public List<Trip> filterByStatus(TripStatus status) {
        return tripRepository.findByStatus(status);
    }

    @Override
    public List<Trip> findBetweenDates(LocalDate start, LocalDate end) {
        return tripRepository.findByStartDateBetween(start, end);
    }

    @Override
    public Map<String, Object> getTripSummary() {
        List<Trip> trips = tripRepository.findAll();
        Map<String, Object> summary = new HashMap<>();
        summary.put("totalTrips", trips.size());
        summary.put("minPrice", trips.stream().mapToDouble(Trip::getPrice).min().orElse(0));
        summary.put("maxPrice", trips.stream().mapToDouble(Trip::getPrice).max().orElse(0));
        summary.put("averagePrice", trips.stream().mapToDouble(Trip::getPrice).average().orElse(0));
        return summary;
    }
}
