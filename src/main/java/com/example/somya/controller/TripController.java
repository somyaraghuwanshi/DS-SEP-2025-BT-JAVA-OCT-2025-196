package com.example.somya.controller;



import com.example.somya.dto.TripDTO;
import com.example.somya.entity.Trip;
import com.example.somya.entity.TripStatus;
import com.example.somya.service.TripService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/trips")   // Base path for all Trip APIs
public class TripController {

    @Autowired
    private TripService tripService;

    // 1. Create Trip
    @PostMapping
    public Trip createTrip(@RequestBody TripDTO dto) {
        return tripService.createTrip(dto);
    }

    // 2. Get All Trips (with pagination & sorting)
    @GetMapping
    public Page<Trip> getAllTrips(Pageable pageable) {
        return tripService.getAllTrips(pageable);
    }

    // 3. Get Trip by ID
    @GetMapping("/{id}")
    public Trip getTripById(@PathVariable Integer id) {
        return tripService.getTripById(id);
    }

    // 4. Update Trip
    @PutMapping("/{id}")
    public Trip updateTrip(@PathVariable Integer id, @RequestBody TripDTO dto) {
        return tripService.updateTrip(id, dto);
    }

    // 5. Delete Trip
    @DeleteMapping("/{id}")
    public void deleteTrip(@PathVariable Integer id) {
        tripService.deleteTrip(id);
    }

    // 6. Search Trips by Destination
    @GetMapping("/search")
    public List<Trip> searchTrips(@RequestParam String destination) {
        return tripService.searchByDestination(destination);
    }

    // 7. Filter Trips by Status
    @GetMapping("/filter")
    public List<Trip> filterTrips(@RequestParam TripStatus status) {
        return tripService.filterByStatus(status);
    }

    // 8. Get Trips Between Dates
    @GetMapping("/daterange")
    public List<Trip> getTripsBetweenDates(@RequestParam LocalDate start,
                                           @RequestParam LocalDate end) {
        return tripService.findBetweenDates(start, end);
    }

    // 9. Get Trip Summary
    @GetMapping("/summary")
    public Map<String, Object> getTripSummary() {
        return tripService.getTripSummary();
    }
}
