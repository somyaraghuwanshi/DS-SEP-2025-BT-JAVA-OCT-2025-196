package com.example.somya.repository;

import org.springframework.stereotype.Repository;
import com.example.somya.entity.Trip;
import com.example.somya.entity.TripStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface TripRepository extends JpaRepository<Trip, Integer> {

    // Hibernate auto-generates queries using method names
    List<Trip> findByDestinationContainingIgnoreCase(String destination);

    List<Trip> findByStatus(TripStatus status);

    List<Trip> findByStartDateBetween(LocalDate start, LocalDate end);
}

